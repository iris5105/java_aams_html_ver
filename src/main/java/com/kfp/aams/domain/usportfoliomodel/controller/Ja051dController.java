package com.kfp.aams.domain.usportfoliomodel.controller;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja051dDto;
import com.kfp.aams.domain.usportfoliomodel.service.Ja051dService;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

/**
 * 자료교환용 테이블 SELECT 문 관리 (w_ja051d) Controller
 */
@Controller
@RequiredArgsConstructor
public class Ja051dController {

    private final Ja051dService ja051dService;
    private final MenuService menuService;

    @GetMapping({
        "/views/w_ja051d",
        "/views/usportfoliomodel/w_ja051d",
        "/views/ledgerinquiry/w_ja051d",
        "/views/systemmanagement/w_ja051d"
    })
    public String view(
            @RequestParam(required = false) String corpGr,
            @RequestParam(required = false) String pgmId,
            @CookieValue(value = "corpGr", required = false) String cookieCorpGr,
            @AuthenticationPrincipal UserPrincipal principal,
            Model model) {

        String resolvedCorpGr = resolveCorpGr(corpGr, cookieCorpGr, principal);
        String resolvedPgmId = (pgmId != null && !pgmId.isBlank()) ? pgmId : "W_JA051D";
        String fullpgm2 = "사무관리 > 원장조회 > 기준가 > 자료교환용 테이블 SELECT 문 관리";
        try {
            var menu = menuService.getMenuByPgmId(resolvedPgmId);
            if (menu != null && menu.getFullpgm2() != null && !menu.getFullpgm2().isBlank()) {
                fullpgm2 = menu.getFullpgm2();
            }
        } catch (Exception ignored) {
        }

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("pgmId", resolvedPgmId);
        model.addAttribute("fullpgm2", fullpgm2);
        return "views/usportfoliomodel/w_ja051d";
    }

    @GetMapping("/api/usportfoliomodel/ja051d/list")
    @ResponseBody
    public List<Ja051dDto> list() {
        return ja051dService.getList();
    }

    @PostMapping("/api/usportfoliomodel/ja051d/save")
    @ResponseBody
    public ResponseEntity<?> save(@RequestBody List<Ja051dDto> rows) {
        try {
            int savedCount = ja051dService.save(rows);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "savedCount", savedCount,
                    "message", "저장되었습니다."
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("success", false, "error", "저장 중 오류가 발생했습니다: " + e.getMessage()));
        }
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
