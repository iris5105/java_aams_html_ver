package com.kfp.aams.domain.differentialprofit.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.differentialprofit.dto.Ja040bDetailDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040bMasterDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040bMedoCalcRequestDto;
import com.kfp.aams.domain.differentialprofit.dto.Ja040bSaveRequestDto;
import com.kfp.aams.domain.differentialprofit.service.Ja040bService;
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
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * W_JA040B 손익차등 투자종목 관리 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja040bController {

    private final Ja040bService service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja040b", "/views/differentialprofit/w_ja040b"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        var menu = menuService.getMenuByPgmId("W_JA040B");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("ymd", workDate);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "손익차등 > 손익차등 투자종목 관리");
        return "views/differentialprofit/w_ja040b";
    }

    @GetMapping("/api/differentialprofit/ja040b/master")
    @ResponseBody
    public List<Ja040bMasterDto> master(@AuthenticationPrincipal UserPrincipal principal,
                                        @RequestParam(required = false) String corpGr,
                                        @RequestParam(required = false) String mcCode,
                                        @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        if (mcCode == null || mcCode.isBlank()) {
            return Collections.emptyList();
        }
        return service.getMasterList(resolveCorpGr(principal, corpGr, savedCorpGr), mcCode.trim());
    }

    @GetMapping("/api/differentialprofit/ja040b/detail")
    @ResponseBody
    public List<Ja040bDetailDto> detail(@AuthenticationPrincipal UserPrincipal principal,
                                        @RequestParam(required = false) String corpGr,
                                        @RequestParam(required = false) String mcCode,
                                        @RequestParam(required = false) String jmCd,
                                        @RequestParam(required = false) BigDecimal jmSeq,
                                        @RequestParam(required = false) String ymd,
                                        @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        if (mcCode == null || mcCode.isBlank() || jmCd == null || jmCd.isBlank() || jmSeq == null || ymd == null || ymd.isBlank()) {
            return Collections.emptyList();
        }
        return service.getDetailList(resolveCorpGr(principal, corpGr, savedCorpGr), mcCode.trim(), jmCd.trim(), jmSeq, ymd.trim());
    }

    @GetMapping("/api/differentialprofit/ja040b/default-sub-funds")
    @ResponseBody
    public List<Map<String, Object>> defaultSubFunds(@AuthenticationPrincipal UserPrincipal principal,
                                                     @RequestParam(required = false) String corpGr,
                                                     @RequestParam(required = false) String mcCode,
                                                     @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        if (mcCode == null || mcCode.isBlank()) {
            return Collections.emptyList();
        }
        return service.getDefaultSubFunds(resolveCorpGr(principal, corpGr, savedCorpGr), mcCode.trim());
    }

    @PostMapping("/api/differentialprofit/ja040b/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal UserPrincipal principal,
                                                    @RequestBody Ja040bSaveRequestDto req,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        String resolvedCorpGr = resolveCorpGr(principal, req != null ? req.getCorpGr() : null, savedCorpGr);
        service.saveAll(req, resolvedCorpGr);
        return ResponseEntity.ok(Map.of("success", true, "message", "저장되었습니다."));
    }

    @PostMapping("/api/differentialprofit/ja040b/medo-calc")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> medoCalc(@AuthenticationPrincipal UserPrincipal principal,
                                                        @RequestBody Ja040bMedoCalcRequestDto req,
                                                        @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        String resolvedCorpGr = resolveCorpGr(principal, req != null ? req.getCorpGr() : null, savedCorpGr);
        return ResponseEntity.ok(service.calcMedoDistribution(req, resolvedCorpGr));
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
