package com.kfp.aams.domain.codemanagement.controller;

import com.kfp.aams.domain.codemanagement.dto.KsdcodeDetailDto;
import com.kfp.aams.domain.codemanagement.dto.KsdcodeMasterDto;
import com.kfp.aams.domain.codemanagement.dto.KsdcodeSaveRequestDto;
import com.kfp.aams.domain.codemanagement.service.KsdcodeService;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * W_KSDCODE (예탁원 코드관리) 컨트롤러
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class KsdcodeController {

    private final KsdcodeService ksdcodeService;
    private final MenuService menuService;

    @GetMapping({"/views/w_ksdcode", "/views/codemanagement/w_ksdcode"})
    public String view(@AuthenticationPrincipal Object principalObj,
                       @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                       Model model) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        var menuDto = menuService.getMenuByPgmId("W_KSDCODE");
        if (menuDto == null) {
            menuDto = menuService.getMenuByPgmId("w_ksdcode");
        }
        String fullpgm2 = (menuDto != null && menuDto.getFullpgm2() != null)
                ? menuDto.getFullpgm2()
                : "사무관리 > 코드관리 > 기본(종목)정보 > 예탁원 코드관리";

        model.addAttribute("fullpgm2", fullpgm2);
        model.addAttribute("corpGr", corpGr);

        return "views/codemanagement/w_ksdcode";
    }

    @GetMapping("/api/codemanagement/ksdcode/master")
    @ResponseBody
    public List<KsdcodeMasterDto> getMasterList() {
        return ksdcodeService.getMasterList();
    }

    @GetMapping("/api/codemanagement/ksdcode/detail")
    @ResponseBody
    public List<KsdcodeDetailDto> getDetailList(@RequestParam("grCd") String grCd) {
        return ksdcodeService.getDetailList(grCd);
    }

    @PostMapping("/api/codemanagement/ksdcode/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@RequestBody KsdcodeSaveRequestDto request) {
        Map<String, Object> res = new HashMap<>();
        try {
            int savedCount = ksdcodeService.save(request);
            res.put("success", true);
            res.put("savedCount", savedCount);
            res.put("message", "저장이 완료되었습니다.");
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException e) {
            res.put("success", false);
            res.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        } catch (Exception e) {
            log.error("W_KSDCODE 저장 실패", e);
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
