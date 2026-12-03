package com.kfp.aams.domain.ledgerinquiry.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.ledgerinquiry.dto.Ja015dDto;
import com.kfp.aams.domain.ledgerinquiry.service.Ja015dService;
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
 * W_JA015D 자산명세표 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja015dController {

    private final Ja015dService service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja015d", "/views/ledgerinquiry/w_ja015d", "/views/reportmanagement/w_ja015d"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getJunyongDateOrDefault(resolvedCorpGr);
        var menu = menuService.getMenuByPgmId("W_JA015D");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("ymd", workDate);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "원장조회 > 자산명세표");
        return "views/ledgerinquiry/w_ja015d";
    }

    @GetMapping("/api/ledgerinquiry/ja015d/list")
    @ResponseBody
    public List<Ja015dDto> list(@AuthenticationPrincipal UserPrincipal principal,
                                @RequestParam(required = false) String corpGr,
                                @RequestParam(required = false, defaultValue = "%") String mgCd,
                                @RequestParam String ymd,
                                @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getFundList(resolveCorpGr(principal, corpGr, savedCorpGr), mgCd, ymd);
    }

    @PostMapping("/api/ledgerinquiry/ja015d/export-text")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> exportText(@AuthenticationPrincipal UserPrincipal principal,
                                                          @RequestBody Map<String, String> payload,
                                                          @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        String resolvedCorpGr = resolveCorpGr(principal, payload != null ? payload.get("corpGr") : null, savedCorpGr);
        String ymd = payload != null ? payload.get("ymd") : "";
        return ResponseEntity.ok(service.exportText(resolvedCorpGr, ymd));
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
