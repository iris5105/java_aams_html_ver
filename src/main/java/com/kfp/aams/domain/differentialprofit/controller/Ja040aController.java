package com.kfp.aams.domain.differentialprofit.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.differentialprofit.dto.*;
import com.kfp.aams.domain.differentialprofit.service.Ja040aService;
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

import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * W_JA040A 손익차등 우선배당율 관리 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja040aController {

    private final Ja040aService service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja040a", "/views/differentialprofit/w_ja040a"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        var menu = menuService.getMenuByPgmId("W_JA040A");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("adminYn", isAdmin(principal) ? "Y" : "N");
        model.addAttribute("workDate", workDate);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "손익차등 > 손익차등 우선배당율 관리");
        return "views/differentialprofit/w_ja040a";
    }

    @GetMapping("/api/differentialprofit/ja040a/master")
    @ResponseBody
    public List<Ja040aMasterDto> master(@AuthenticationPrincipal UserPrincipal principal,
                                        @RequestParam(required = false) String corpGr,
                                        @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getMasterList(resolveCorpGr(principal, corpGr, savedCorpGr));
    }

    @GetMapping("/api/differentialprofit/ja040a/detail")
    @ResponseBody
    public List<Ja040aDetailDto> detail(@AuthenticationPrincipal UserPrincipal principal,
                                        @RequestParam(required = false) String corpGr,
                                        @RequestParam(required = false) String mcCode,
                                        @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        if (mcCode == null || mcCode.isBlank()) {
            return Collections.emptyList();
        }
        return service.getDetailList(resolveCorpGr(principal, corpGr, savedCorpGr), mcCode.trim());
    }

    @GetMapping("/api/differentialprofit/ja040a/prepan")
    @ResponseBody
    public List<Ja040aPrepanDto> prepan(@AuthenticationPrincipal UserPrincipal principal,
                                        @RequestParam(required = false) String corpGr,
                                        @RequestParam(required = false) String mcCode,
                                        @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        if (mcCode == null || mcCode.isBlank()) {
            return Collections.emptyList();
        }
        return service.getPrepanList(resolveCorpGr(principal, corpGr, savedCorpGr), mcCode.trim());
    }

    @GetMapping("/api/differentialprofit/ja040a/above-popup")
    @ResponseBody
    public List<Ja040aAbovePopupDto> abovePopup(@RequestParam(required = false) String aboveGb) {
        if (aboveGb == null || aboveGb.isBlank()) {
            return Collections.emptyList();
        }
        return service.getAbovePopupList(aboveGb.trim());
    }

    @PostMapping("/api/differentialprofit/ja040a/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal UserPrincipal principal,
                                                    @RequestBody Ja040aSaveRequestDto req,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        String resolvedCorpGr = resolveCorpGr(principal, req != null ? req.getCorpGr() : null, savedCorpGr);
        service.saveAll(req, resolvedCorpGr);
        return ResponseEntity.ok(Map.of("success", true, "message", "저장되었습니다."));
    }

    private boolean isAdmin(UserPrincipal principal) {
        return principal != null && "Y".equalsIgnoreCase(principal.getAdminYn());
    }

    private String resolveCorpGr(UserPrincipal principal, String paramCorpGr, String savedCorpGr) {
        if (!isAdmin(principal) && principal != null && principal.getCorpGr() != null && !principal.getCorpGr().isBlank()) {
            String userCorpGr = principal.getCorpGr().trim();
            if (paramCorpGr != null && !paramCorpGr.isBlank() && !userCorpGr.equals(paramCorpGr.trim())) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "운용사 변경은 관리자만 가능합니다.");
            }
            return userCorpGr;
        }
        if (paramCorpGr != null && !paramCorpGr.isBlank()) return paramCorpGr.trim();
        if (savedCorpGr != null && !savedCorpGr.isBlank()) return savedCorpGr.trim();
        if (principal != null && principal.getCorpGr() != null && !principal.getCorpGr().isBlank()) {
            return principal.getCorpGr().trim();
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹(corpGr) 정보가 필요합니다.");
    }
}
