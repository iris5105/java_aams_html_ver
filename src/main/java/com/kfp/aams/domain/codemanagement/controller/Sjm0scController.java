package com.kfp.aams.domain.codemanagement.controller;

import com.kfp.aams.domain.codemanagement.dto.Sjm0scDto;
import com.kfp.aams.domain.codemanagement.service.Sjm0scService;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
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
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * W_SJM0SC (상장(타사)집합투자증권 종목관리) 컨트롤러
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class Sjm0scController {

    private final Sjm0scService sjm0scService;
    private final MenuService menuService;

    @GetMapping({"/views/w_sjm0sc", "/views/codemanagement/w_sjm0sc"})
    public String view(@AuthenticationPrincipal Object principalObj,
                       @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                       Model model) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        var menuDto = menuService.getMenuByPgmId("W_SJM0SC");
        if (menuDto == null) {
            menuDto = menuService.getMenuByPgmId("w_sjm0sc");
        }
        String fullpgm2 = (menuDto != null && menuDto.getFullpgm2() != null)
                ? menuDto.getFullpgm2()
                : "사무관리 > 코드관리 > 기본(종목)정보 > 상장(타사)집합투자증권 종목관리";

        model.addAttribute("fullpgm2", fullpgm2);
        model.addAttribute("corpGr", corpGr);

        return "views/codemanagement/w_sjm0sc";
    }

    @GetMapping("/api/codemanagement/sjm0sc/list")
    @ResponseBody
    public List<Sjm0scDto> getList(@AuthenticationPrincipal Object principalObj,
                                   @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                   @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                   @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        return sjm0scService.getList(corpGr);
    }

    @GetMapping("/api/codemanagement/sjm0sc/next-code")
    @ResponseBody
    public Map<String, Object> getNextCode(@AuthenticationPrincipal Object principalObj,
                                           @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                           @RequestParam(name = "tasaCd", required = false) String tasaCd,
                                           @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                           @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        return sjm0scService.getNextCode(corpGr, tasaCd);
    }

    @PostMapping("/api/codemanagement/sjm0sc/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal Object principalObj,
                                                    @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                                    @RequestBody List<Sjm0scDto> list,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        Map<String, Object> response = new HashMap<>();
        try {
            if (corpGr == null || corpGr.isBlank()) {
                response.put("success", false);
                response.put("message", "회사그룹 정보가 누락되었습니다.");
                return ResponseEntity.badRequest().body(response);
            }
            sjm0scService.save(corpGr, list);
            response.put("success", true);
            response.put("message", "저장이 완료되었습니다.");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Failed to save sjm0sc", e);
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    private String resolveCorpGr(String paramCorpGr, String savedCorpGr, String cookieCorpGr, UserPrincipal principal) {
        if (paramCorpGr != null && !paramCorpGr.isBlank()) {
            return paramCorpGr.trim();
        }
        if (savedCorpGr != null && !savedCorpGr.isBlank()) {
            return savedCorpGr.trim();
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
