package com.kfp.aams.domain.foreignassetmanagement.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035eCodeDto;
import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035eDto;
import com.kfp.aams.domain.foreignassetmanagement.service.Ja035eService;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * W_JA035E 해외주식 권리(증자/분할/기타) 등록 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja035eController {

    private final Ja035eService service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja035e", "/views/foreignassetmanagement/w_ja035e"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @RequestParam(required = false) String ymd,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        String selectedYmd = (ymd == null || ymd.isBlank()) ? workDate : ymd;
        var menu = menuService.getMenuByPgmId("W_JA035E");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("initialYmd", selectedYmd);
        model.addAttribute("ymd", selectedYmd);
        model.addAttribute("initTrCd", "G31");
        model.addAttribute("trDates", service.getHighlightDates(resolvedCorpGr));
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "사무관리 > 외화자산운용 > 외화 종목 및 권리관리 > 해외주식 권리관리");
        return "views/foreignassetmanagement/w_ja035e";
    }

    @GetMapping("/api/foreignassetmanagement/ja035e/list")
    @ResponseBody
    public List<Ja035eDto> list(@AuthenticationPrincipal UserPrincipal principal,
                                @RequestParam(required = false) String corpGr,
                                @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                @RequestParam String ymd,
                                @RequestParam String trCd,
                                @RequestParam(required = false) String rcd,
                                @RequestParam(required = false) String currency) {
        return service.getList(resolveCorpGr(principal, corpGr, savedCorpGr), ymd, trCd, rcd, currency);
    }

    @GetMapping("/api/foreignassetmanagement/ja035e/sym0yz-by-jm")
    @ResponseBody
    public List<Ja035eDto> sym0yzByJm(@AuthenticationPrincipal UserPrincipal principal,
                                      @RequestParam(required = false) String corpGr,
                                      @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                      @RequestParam String ymd,
                                      @RequestParam String trCd,
                                      @RequestParam String jmCd,
                                      @RequestParam(required = false) String excludeFundCd) {
        return service.getSym0yzByJm(resolveCorpGr(principal, corpGr, savedCorpGr), ymd, trCd, jmCd, excludeFundCd);
    }

    @GetMapping("/api/foreignassetmanagement/ja035e/code-list")
    @ResponseBody
    public List<Ja035eCodeDto> codeList(@AuthenticationPrincipal UserPrincipal principal,
                                        @RequestParam(required = false) String corpGr,
                                        @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                        @RequestParam String trCd,
                                        @RequestParam String ymd) {
        return service.getCodeList(resolveCorpGr(principal, corpGr, savedCorpGr), trCd, ymd);
    }

    @GetMapping("/api/foreignassetmanagement/ja035e/dates")
    @ResponseBody
    public List<String> dates(@AuthenticationPrincipal UserPrincipal principal,
                              @RequestParam(required = false) String corpGr,
                              @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getHighlightDates(resolveCorpGr(principal, corpGr, savedCorpGr));
    }

    @GetMapping("/api/foreignassetmanagement/ja035e/past-tr-cds")
    @ResponseBody
    public List<String> pastTrCds(@AuthenticationPrincipal UserPrincipal principal,
                                  @RequestParam(required = false) String corpGr,
                                  @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                  @RequestParam String ymd) {
        return service.getPastTrCds(resolveCorpGr(principal, corpGr, savedCorpGr), ymd);
    }

    @GetMapping("/api/foreignassetmanagement/ja035e/tax-per")
    @ResponseBody
    public Map<String, BigDecimal> taxPer(@AuthenticationPrincipal UserPrincipal principal,
                                          @RequestParam(required = false) String corpGr,
                                          @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                          @RequestParam String trustee) {
        BigDecimal val = service.getTaxPer(resolveCorpGr(principal, corpGr, savedCorpGr), trustee);
        return Map.of("taxPer", val != null ? val : BigDecimal.ZERO);
    }

    @GetMapping("/api/foreignassetmanagement/ja035e/next-pyunga-join")
    @ResponseBody
    public Map<String, String> nextPyungaJoin(@RequestParam String ymd) {
        String key = service.nextPyungaJoin(ymd);
        return Map.of("pyungaJoin", key != null ? key : "");
    }

    @PostMapping("/api/foreignassetmanagement/ja035e/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal UserPrincipal principal,
                                                    @RequestParam(required = false) String corpGr,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @RequestParam String ymd,
                                                    @RequestParam String trCd,
                                                    @RequestBody List<Ja035eDto> rows) {
        int count = service.save(resolveCorpGr(principal, corpGr, savedCorpGr), ymd, trCd, rows);
        return ResponseEntity.ok(Map.of("success", true, "count", count, "message", "저장되었습니다."));
    }

    private String resolveCorpGr(UserPrincipal principal, String requestCorpGr, String savedCorpGr) {
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        if ("Y".equalsIgnoreCase(principal.getAdminYn())) {
            if (requestCorpGr != null && !requestCorpGr.isBlank()) return requestCorpGr.trim();
            if (savedCorpGr != null && !savedCorpGr.isBlank()) return savedCorpGr.trim();
        }
        return principal.getCorpGr() != null ? principal.getCorpGr().trim() : "";
    }
}
