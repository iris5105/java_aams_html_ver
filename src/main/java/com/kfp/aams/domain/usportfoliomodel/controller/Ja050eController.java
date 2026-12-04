package com.kfp.aams.domain.usportfoliomodel.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja050eDto;
import com.kfp.aams.domain.usportfoliomodel.service.Ja050eService;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

/**
 * 기준가격 명세표 (w_ja050e) Controller
 */
@Controller
@RequiredArgsConstructor
public class Ja050eController {

    private final Ja050eService ja050eService;
    private final WorkDateService workDateService;
    private final MenuService menuService;

    @GetMapping({
        "/views/w_ja050e",
        "/views/usportfoliomodel/w_ja050e",
        "/views/ledgerinquiry/w_ja050e",
        "/views/systemmanagement/w_ja050e"
    })
    public String view(
            @RequestParam(required = false) String corpGr,
            @RequestParam(required = false) String pgmId,
            @CookieValue(value = "corpGr", required = false) String cookieCorpGr,
            @AuthenticationPrincipal UserPrincipal principal,
            Model model) {

        String resolvedCorpGr = resolveCorpGr(corpGr, cookieCorpGr, principal);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);

        String resolvedPgmId = (pgmId != null && !pgmId.isBlank()) ? pgmId : "W_JA050E";
        String fullpgm2 = "사무관리 > 원장조회 > 기준가 > 기준가격 명세표";
        try {
            var menu = menuService.getMenuByPgmId(resolvedPgmId);
            if (menu != null && menu.getFullpgm2() != null && !menu.getFullpgm2().isBlank()) {
                fullpgm2 = menu.getFullpgm2();
            }
        } catch (Exception ignored) {
        }

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("initialYmd", workDate);
        model.addAttribute("workDate", workDate);
        model.addAttribute("ymd", workDate);
        model.addAttribute("pgmId", resolvedPgmId);
        model.addAttribute("fullpgm2", fullpgm2);
        return "views/usportfoliomodel/w_ja050e";
    }

    @GetMapping("/api/usportfoliomodel/ja050e/list")
    @ResponseBody
    public List<Ja050eDto> list(
            @RequestParam(required = false) String corpGr,
            @RequestParam String ymd,
            @CookieValue(value = "corpGr", required = false) String cookieCorpGr,
            @AuthenticationPrincipal UserPrincipal principal) {
        String resolvedCorpGr = resolveCorpGr(corpGr, cookieCorpGr, principal);
        return ja050eService.getList(resolvedCorpGr, ymd);
    }

    @GetMapping("/api/usportfoliomodel/ja050e/check-open-ymd")
    @ResponseBody
    public Map<String, Object> checkOpenYmd(@RequestParam String ymd) {
        boolean open = ja050eService.isOpenYmd(ymd);
        return Map.of("open", open);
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
