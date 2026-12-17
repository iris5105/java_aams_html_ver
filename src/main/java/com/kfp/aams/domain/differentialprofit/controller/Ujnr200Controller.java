package com.kfp.aams.domain.differentialprofit.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

/**
 * W_UJNR200 집합투자증권 명세부 출력 컨트롤러 (단독 RD 리포트 뷰어)
 */
@Controller
@RequiredArgsConstructor
public class Ujnr200Controller {

    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ujnr200", "/views/differentialprofit/w_ujnr200"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        var menu = menuService.getMenuByPgmId("W_UJNR200");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("initialYmd", workDate);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "손익차등 > 집합투자증권 명세부 출력");
        return "views/differentialprofit/w_ujnr200";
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
