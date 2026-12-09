package com.kfp.aams.domain.reportmanagement.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.reportmanagement.dto.Ja060dDto;
import com.kfp.aams.domain.reportmanagement.service.Ja060dService;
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * W_JA060D 운용역정보 및 규모 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja060dController {

    private final Ja060dService service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja060d", "/views/reportmanagement/w_ja060d"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        String fYmd = service.calcBungiYmd(workDate, -13);
        String tYmd = service.calcBungiYmd(workDate, -1);
        var menu = menuService.getMenuByPgmId("W_JA060D");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("fYmd", fYmd);
        model.addAttribute("tYmd", tYmd);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "보고서 > 운용역정보 및 규모");
        return "views/reportmanagement/w_ja060d";
    }

    @GetMapping("/api/reportmanagement/ja060d/list")
    @ResponseBody
    public List<Ja060dDto> list(@AuthenticationPrincipal UserPrincipal principal,
                                @RequestParam(required = false) String corpGr,
                                @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                @RequestParam String fYmd,
                                @RequestParam String tYmd) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        return service.getList(resolvedCorpGr, fYmd, tYmd);
    }

    @PostMapping("/api/reportmanagement/ja060d/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal UserPrincipal principal,
                                                    @RequestParam(required = false) String corpGr,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @RequestBody List<Ja060dDto> rows) {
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

    private String resolveCorpGr(UserPrincipal principal, String paramCorpGr, String savedCorpGr) {
        if (paramCorpGr != null && !paramCorpGr.isBlank()) return paramCorpGr.trim();
        if (savedCorpGr != null && !savedCorpGr.isBlank()) return savedCorpGr.trim();
        if (principal != null && principal.getCorpGr() != null && !principal.getCorpGr().isBlank()) {
            return principal.getCorpGr().trim();
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹(corpGr) 정보가 필요합니다.");
    }
}
