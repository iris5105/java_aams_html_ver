package com.kfp.aams.domain.codemanagement.controller;

import com.kfp.aams.domain.codemanagement.dto.Ja990bAddDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bMasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990bSaveRequestDto;
import com.kfp.aams.domain.codemanagement.service.Ja990bService;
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
 * W_JA990B (매매처) 컨트롤러
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class Ja990bController {

    private final Ja990bService ja990bService;
    private final MenuService menuService;

    @GetMapping({"/views/w_ja990b", "/views/codemanagement/w_ja990b"})
    public String view(@AuthenticationPrincipal Object principalObj,
                       @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                       Model model) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        var menuDto = menuService.getMenuByPgmId("W_JA990B");
        if (menuDto == null) {
            menuDto = menuService.getMenuByPgmId("w_ja990b");
        }
        String fullpgm2 = (menuDto != null && menuDto.getFullpgm2() != null)
                ? menuDto.getFullpgm2()
                : "사무관리 > 코드관리 > 기본(종목)정보 > 매매처";

        model.addAttribute("fullpgm2", fullpgm2);
        model.addAttribute("corpGr", corpGr);

        return "views/codemanagement/w_ja990b";
    }

    @GetMapping("/api/codemanagement/ja990b/master")
    @ResponseBody
    public List<Ja990bMasterDto> getMasterList(@AuthenticationPrincipal Object principalObj,
                                               @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                               @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                               @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        return ja990bService.getMasterList(corpGr);
    }

    @GetMapping("/api/codemanagement/ja990b/detail")
    @ResponseBody
    public List<Ja990bDetailDto> getDetailList(@AuthenticationPrincipal Object principalObj,
                                               @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                               @RequestParam(name = "trCoCd", required = false) String trCoCd,
                                               @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                               @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        return ja990bService.getDetailList(corpGr, trCoCd);
    }

    @GetMapping("/api/codemanagement/ja990b/add-candidates")
    @ResponseBody
    public List<Ja990bAddDto> getAddCandidates(@AuthenticationPrincipal Object principalObj,
                                               @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                               @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                               @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        return ja990bService.getAddCandidates(corpGr);
    }

    @PostMapping("/api/codemanagement/ja990b/add")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addCandidate(@AuthenticationPrincipal Object principalObj,
                                                            @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                                            @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                            @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                                                            @RequestBody Ja990bAddDto candidate) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        Map<String, Object> res = new HashMap<>();
        try {
            ja990bService.addFromCandidate(corpGr, candidate);
            res.put("success", true);
            res.put("message", "매매처가 추가되었습니다.");
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException e) {
            res.put("success", false);
            res.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        } catch (Exception e) {
            log.error("W_JA990B 매매처 추가 실패", e);
            res.put("success", false);
            res.put("message", "매매처 추가 중 오류가 발생했습니다.");
            return ResponseEntity.internalServerError().body(res);
        }
    }

    @PostMapping("/api/codemanagement/ja990b/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal Object principalObj,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                                                    @RequestBody Ja990bSaveRequestDto request) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(request != null ? request.getCorpGr() : null, savedCorpGr, cookieCorpGr, principal);
        if (request != null && (request.getCorpGr() == null || request.getCorpGr().isBlank())) {
            request.setCorpGr(corpGr);
        }

        Map<String, Object> res = new HashMap<>();
        try {
            int savedCount = ja990bService.save(request);
            res.put("success", true);
            res.put("savedCount", savedCount);
            res.put("message", "저장이 완료되었습니다.");
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException e) {
            res.put("success", false);
            res.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        } catch (Exception e) {
            log.error("W_JA990B 저장 실패", e);
            res.put("success", false);
            res.put("message", "저장 중 오류가 발생했습니다.");
            return ResponseEntity.internalServerError().body(res);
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
        return principal != null ? principal.getCorpGr() : null;
    }
}
