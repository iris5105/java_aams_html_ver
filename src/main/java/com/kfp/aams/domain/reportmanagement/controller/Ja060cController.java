package com.kfp.aams.domain.reportmanagement.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.reportmanagement.dto.Ja060cDto;
import com.kfp.aams.domain.reportmanagement.dto.Ja060cPopupDto;
import com.kfp.aams.domain.reportmanagement.service.Ja060cService;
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

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * W_JA060C 분기 운용보고서 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja060cController {

    private final Ja060cService service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja060c", "/views/reportmanagement/w_ja060c"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        LocalDate twoMonthsAgo = LocalDate.now().minusMonths(2);
        String yyyy = String.valueOf(twoMonthsAgo.getYear());

        int workMonth = 1;
        try {
            workMonth = LocalDate.parse(workDate.replace(".", "-").trim()).getMonthValue();
        } catch (Exception ignored) {
        }
        int defaultQuarter;
        if (workMonth >= 2 && workMonth <= 4) defaultQuarter = 1;
        else if (workMonth >= 5 && workMonth <= 7) defaultQuarter = 2;
        else if (workMonth >= 8 && workMonth <= 10) defaultQuarter = 3;
        else defaultQuarter = 4;

        var menu = menuService.getMenuByPgmId("W_JA060C");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("yyyy", yyyy);
        model.addAttribute("defaultQuarter", defaultQuarter);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "보고서 > 분기 운용보고서");
        return "views/reportmanagement/w_ja060c";
    }

    @GetMapping("/api/reportmanagement/ja060c/list")
    @ResponseBody
    public List<Ja060cDto> list(@AuthenticationPrincipal UserPrincipal principal,
                                @RequestParam(required = false) String corpGr,
                                @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                @RequestParam String fYmd,
                                @RequestParam String tYmd) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        return service.getList(resolvedCorpGr, fYmd, tYmd);
    }

    @PostMapping("/api/reportmanagement/ja060c/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal UserPrincipal principal,
                                                    @RequestParam(required = false) String corpGr,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @RequestBody List<Ja060cDto> rows) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        Map<String, Object> result = new HashMap<>();
        try {
            int savedCount = service.saveAll(resolvedCorpGr, rows);
            result.put("success", true);
            result.put("savedCount", savedCount);
            result.put("message", "저장되었습니다.");
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        }
    }

    @GetMapping("/api/reportmanagement/ja060c/popup-skt0gi")
    @ResponseBody
    public List<Ja060cPopupDto> popupSkt0gi(@AuthenticationPrincipal UserPrincipal principal,
                                            @RequestParam(required = false) String corpGr,
                                            @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                            @RequestParam String fundCd,
                                            @RequestParam(required = false) String m0,
                                            @RequestParam(required = false) String m1,
                                            @RequestParam(required = false) String m3,
                                            @RequestParam(required = false) String m6,
                                            @RequestParam(required = false) String m9,
                                            @RequestParam(required = false) String yy) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        return service.getPopupSkt0gi(resolvedCorpGr, fundCd, Arrays.asList(m0, m1, m3, m6, m9, yy));
    }

    private String resolveCorpGr(UserPrincipal principal, String paramCorpGr, String savedCorpGr) {
        if (paramCorpGr != null && !paramCorpGr.isBlank()) return paramCorpGr.trim();
        if (savedCorpGr != null && !savedCorpGr.isBlank()) return savedCorpGr.trim();
        if (principal != null && principal.getCorpGr() != null && !principal.getCorpGr().isBlank()) {
            return principal.getCorpGr().trim();
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹(corpGr) 정보가 필요합니다.");
    }
}
