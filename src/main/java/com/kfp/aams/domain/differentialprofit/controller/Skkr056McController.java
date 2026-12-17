package com.kfp.aams.domain.differentialprofit.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.differentialprofit.dto.Skkr056McDto;
import com.kfp.aams.domain.differentialprofit.dto.Skkr056PopupDto;
import com.kfp.aams.domain.differentialprofit.service.Skkr056McService;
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
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * W_SKKR056_MC 손익차등 일 예상손익 계산현황 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Skkr056McController {

    private final Skkr056McService service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_skkr056_mc", "/views/differentialprofit/w_skkr056_mc"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        var menu = menuService.getMenuByPgmId("W_SKKR056_MC");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("ymd", workDate);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "손익차등 > 손익차등 일 예상손익 계산현황");
        return "views/differentialprofit/w_skkr056_mc";
    }

    @GetMapping("/api/differentialprofit/skkr056-mc/dates")
    @ResponseBody
    public List<String> dates(@AuthenticationPrincipal UserPrincipal principal,
                              @RequestParam(required = false) String corpGr,
                              @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getHighlightDates(resolveCorpGr(principal, corpGr, savedCorpGr));
    }

    @GetMapping("/api/differentialprofit/skkr056-mc/list")
    @ResponseBody
    public List<Skkr056McDto> list(@AuthenticationPrincipal UserPrincipal principal,
                                   @RequestParam(required = false) String corpGr,
                                   @RequestParam String ymd,
                                   @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getList(resolveCorpGr(principal, corpGr, savedCorpGr), ymd);
    }

    @GetMapping("/api/differentialprofit/skkr056-mc/popup")
    @ResponseBody
    public List<Skkr056PopupDto> popup(@AuthenticationPrincipal UserPrincipal principal,
                                        @RequestParam(required = false) String corpGr,
                                        @RequestParam String ymd,
                                        @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getPopupList(resolveCorpGr(principal, corpGr, savedCorpGr), ymd);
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
