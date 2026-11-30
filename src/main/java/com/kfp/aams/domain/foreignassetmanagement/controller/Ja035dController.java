package com.kfp.aams.domain.foreignassetmanagement.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035dCodeDto;
import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035dDto;
import com.kfp.aams.domain.foreignassetmanagement.service.Ja035dService;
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
 * W_JA035D 해외주식 권리(배당) 등록 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja035dController {

    private final Ja035dService service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja035d", "/views/foreignassetmanagement/w_ja035d"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @RequestParam(required = false) String ymd,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        String selectedYmd = (ymd == null || ymd.isBlank()) ? workDate : ymd;
        var menu = menuService.getMenuByPgmId("W_JA035D");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("initialYmd", selectedYmd);
        model.addAttribute("ymd", selectedYmd);
        model.addAttribute("initTrCd", "G11");
        model.addAttribute("trDates", service.getHighlightDates(resolvedCorpGr));
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "사무관리 > 외화자산운용 > 외화 종목 및 권리관리 > 해외주식 배당관리");
        return "views/foreignassetmanagement/w_ja035d";
    }

    @GetMapping("/api/foreignassetmanagement/ja035d/list")
    @ResponseBody
    public List<Ja035dDto> list(@AuthenticationPrincipal UserPrincipal principal,
                                @RequestParam(required = false) String corpGr,
                                @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                @RequestParam String ymd,
                                @RequestParam String trCd,
                                @RequestParam(required = false) String rcd,
                                @RequestParam(required = false) String currency) {
        return service.getList(resolveCorpGr(principal, corpGr, savedCorpGr), ymd, trCd, rcd, currency);
    }

    @GetMapping("/api/foreignassetmanagement/ja035d/code-list")
    @ResponseBody
    public List<Ja035dCodeDto> codeList(@AuthenticationPrincipal UserPrincipal principal,
                                        @RequestParam(required = false) String corpGr,
                                        @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                        @RequestParam String trCd,
                                        @RequestParam String ymd) {
        return service.getCodeList(resolveCorpGr(principal, corpGr, savedCorpGr), trCd, ymd);
    }

    @GetMapping("/api/foreignassetmanagement/ja035d/dates")
    @ResponseBody
    public List<String> dates(@AuthenticationPrincipal UserPrincipal principal,
                              @RequestParam(required = false) String corpGr,
                              @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getHighlightDates(resolveCorpGr(principal, corpGr, savedCorpGr));
    }

    @GetMapping("/api/foreignassetmanagement/ja035d/past-tr-cds")
    @ResponseBody
    public List<String> pastTrCds(@AuthenticationPrincipal UserPrincipal principal,
                                  @RequestParam(required = false) String corpGr,
                                  @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                  @RequestParam String ymd) {
        return service.getPastTrCds(resolveCorpGr(principal, corpGr, savedCorpGr), ymd);
    }

    @GetMapping("/api/foreignassetmanagement/ja035d/tax-per")
    @ResponseBody
    public Map<String, BigDecimal> taxPer(@AuthenticationPrincipal UserPrincipal principal,
                                          @RequestParam(required = false) String corpGr,
                                          @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                          @RequestParam String trustee) {
        BigDecimal val = service.getTaxPer(resolveCorpGr(principal, corpGr, savedCorpGr), trustee);
        return Map.of("taxPer", val != null ? val : BigDecimal.ZERO);
    }

    @GetMapping("/api/foreignassetmanagement/ja035d/next-pyunga-join")
    @ResponseBody
    public Map<String, String> nextPyungaJoin(@RequestParam String ymd) {
        String key = service.nextPyungaJoin(ymd);
        return Map.of("pyungaJoin", key != null ? key : "");
    }

    @PostMapping("/api/foreignassetmanagement/ja035d/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal UserPrincipal principal,
                                                    @RequestParam(required = false) String corpGr,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @RequestParam String ymd,
                                                    @RequestParam String trCd,
                                                    @RequestBody List<Ja035dDto> rows) {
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
