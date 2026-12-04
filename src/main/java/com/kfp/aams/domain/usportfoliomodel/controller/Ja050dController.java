package com.kfp.aams.domain.usportfoliomodel.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 분개장 출력 (w_ja050d) Controller
 */
@Controller
@RequiredArgsConstructor
public class Ja050dController {

    private final WorkDateService workDateService;
    private final MenuService menuService;

    @GetMapping({
        "/views/w_ja050d",
        "/views/usportfoliomodel/w_ja050d",
        "/views/ledgerinquiry/w_ja050d",
        "/views/systemmanagement/w_ja050d"
    })
    public String view(
            @RequestParam(required = false) String corpGr,
            @RequestParam(required = false) String pgmId,
            @CookieValue(value = "corpGr", required = false) String cookieCorpGr,
            @AuthenticationPrincipal UserPrincipal principal,
            Model model) {

        String resolvedCorpGr = resolveCorpGr(corpGr, cookieCorpGr, principal);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);

        String resolvedPgmId = (pgmId != null && !pgmId.isBlank()) ? pgmId : "W_JA050D";
        String fullpgm2 = "사무관리 > 원장조회 > 기준가 > 분개장 출력";
        try {
            var menu = menuService.getMenuByPgmId(resolvedPgmId);
            if (menu != null && menu.getFullpgm2() != null && !menu.getFullpgm2().isBlank()) {
                fullpgm2 = menu.getFullpgm2();
            }
        } catch (Exception ignored) {
        }

        boolean isAdminOrAams = false;
        if (principal != null && principal.getAuthorities() != null) {
            isAdminOrAams = principal.getAuthorities().stream()
                    .anyMatch(a -> "ROLE_ADMIN".equalsIgnoreCase(a.getAuthority())
                            || "ADMIN".equalsIgnoreCase(a.getAuthority())
                            || "AAMS".equalsIgnoreCase(a.getAuthority()));
        }

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("initialYmd", workDate);
        model.addAttribute("workDate", workDate);
        model.addAttribute("ymd", workDate);
        model.addAttribute("isAdminOrAams", isAdminOrAams);
        model.addAttribute("pgmId", resolvedPgmId);
        model.addAttribute("fullpgm2", fullpgm2);
        return "views/usportfoliomodel/w_ja050d";
    }

    private String resolveCorpGr(String corpGr, String cookieCorpGr, UserPrincipal principal) {
        if (corpGr != null && !corpGr.isBlank()) {
            return corpGr.trim();
        }
        if (cookieCorpGr != null && !cookieCorpGr.isBlank()) {
            return cookieCorpGr.trim();
        }
        if (principal != null && principal.getCorpGr() != null && !principal.getCorpGr().isBlank()) {
            return principal.getCorpGr().trim();
        }
        return null;
    }
}
