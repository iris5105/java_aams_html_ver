package com.kfp.aams.domain.differentialprofit.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.differentialprofit.dto.Szze170Dto;
import com.kfp.aams.domain.differentialprofit.service.Szze170Service;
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

import java.util.List;
import java.util.Map;

/**
 * W_SZZE170 펀드기본정보 등록 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Szze170Controller {

    private final Szze170Service service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_szze170", "/views/differentialprofit/w_szze170"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        var menu = menuService.getMenuByPgmId("W_SZZE170");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "손익차등 > 펀드기본정보 등록");
        return "views/differentialprofit/w_szze170";
    }

    @GetMapping("/api/differentialprofit/szze170/list")
    @ResponseBody
    public List<Szze170Dto> list(@AuthenticationPrincipal UserPrincipal principal,
                                 @RequestParam(required = false) String corpGr,
                                 @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getList(resolveCorpGr(principal, corpGr, savedCorpGr));
    }

    @GetMapping("/api/differentialprofit/szze170/new-row-defaults")
    @ResponseBody
    public Szze170Dto newRowDefaults(@AuthenticationPrincipal UserPrincipal principal,
                                     @RequestParam(required = false) String corpGr,
                                     @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                     @RequestParam(required = false) String seriesGb) {
        return service.getNewRowDefaults(resolveCorpGr(principal, corpGr, savedCorpGr), seriesGb);
    }

    @GetMapping("/api/differentialprofit/szze170/next-mc-fund-cd")
    @ResponseBody
    public Map<String, String> nextMcFundCd(@AuthenticationPrincipal UserPrincipal principal,
                                            @RequestParam(required = false) String corpGr,
                                            @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                            @RequestParam String mcCode) {
        String fundCd = service.getNextMcFundCd(resolveCorpGr(principal, corpGr, savedCorpGr), mcCode);
        return Map.of("fundCd", fundCd != null ? fundCd : "");
    }

    @PostMapping("/api/differentialprofit/szze170/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal UserPrincipal principal,
                                                    @RequestParam(required = false) String corpGr,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @RequestBody List<Szze170Dto> rows) {
        int count = service.save(resolveCorpGr(principal, corpGr, savedCorpGr), rows);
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
