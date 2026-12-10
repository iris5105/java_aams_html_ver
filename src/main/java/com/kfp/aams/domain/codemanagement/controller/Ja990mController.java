package com.kfp.aams.domain.codemanagement.controller;

import com.kfp.aams.domain.codemanagement.dto.Ja990mDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990mMasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990mSaveRequestDto;
import com.kfp.aams.domain.codemanagement.service.Ja990mService;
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
 * W_JA990M (선물/옵션 수수료율 등록) 컨트롤러
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class Ja990mController {

    private final Ja990mService ja990mService;
    private final MenuService menuService;

    @GetMapping({"/views/w_ja990m", "/views/codemanagement/w_ja990m"})
    public String view(@AuthenticationPrincipal Object principalObj,
                       @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                       Model model) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        var menuDto = menuService.getMenuByPgmId("W_JA990M");
        if (menuDto == null) {
            menuDto = menuService.getMenuByPgmId("w_ja990m");
        }
        String fullpgm2 = (menuDto != null && menuDto.getFullpgm2() != null)
                ? menuDto.getFullpgm2()
                : "사무관리 > 코드관리 > 기본(종목)정보 > 선물/옵션 수수료율 등록";

        model.addAttribute("fullpgm2", fullpgm2);
        model.addAttribute("corpGr", corpGr);

        return "views/codemanagement/w_ja990m";
    }

    @GetMapping("/api/codemanagement/ja990m/master")
    @ResponseBody
    public List<Ja990mMasterDto> getMasterList(@AuthenticationPrincipal Object principalObj,
                                               @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                               @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                               @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        return ja990mService.getMasterList(corpGr);
    }

    @GetMapping("/api/codemanagement/ja990m/detail")
    @ResponseBody
    public List<Ja990mDetailDto> getDetailList(@AuthenticationPrincipal Object principalObj,
                                               @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                               @RequestParam(name = "trCoCd", required = false) String trCoCd,
                                               @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                               @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        return ja990mService.getDetailList(corpGr, trCoCd);
    }

    @PostMapping("/api/codemanagement/ja990m/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal Object principalObj,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                                                    @RequestBody Ja990mSaveRequestDto request) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(request != null ? request.getCorpGr() : null, savedCorpGr, cookieCorpGr, principal);
        if (request != null && (request.getCorpGr() == null || request.getCorpGr().isBlank())) {
            request.setCorpGr(corpGr);
        }

        Map<String, Object> res = new HashMap<>();
        try {
            int savedCount = ja990mService.save(request);
            res.put("success", true);
            res.put("savedCount", savedCount);
            res.put("message", "저장이 완료되었습니다.");
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException e) {
            res.put("success", false);
            res.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        } catch (Exception e) {
            log.error("W_JA990M 저장 실패", e);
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
