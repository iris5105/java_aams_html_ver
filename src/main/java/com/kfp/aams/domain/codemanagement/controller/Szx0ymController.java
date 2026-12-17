package com.kfp.aams.domain.codemanagement.controller;

import com.kfp.aams.domain.codemanagement.dto.Szx0ymDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Szx0ymMasterDto;
import com.kfp.aams.domain.codemanagement.dto.Szx0ymSaveRequestDto;
import com.kfp.aams.domain.codemanagement.service.Szx0ymService;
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
 * W_SZX0YM (년월관리) 컨트롤러
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class Szx0ymController {

    private final Szx0ymService szx0ymService;
    private final MenuService menuService;

    @GetMapping({"/views/w_szx0ym", "/views/codemanagement/w_szx0ym"})
    public String view(@AuthenticationPrincipal Object principalObj,
                       @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                       Model model) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        var menuDto = menuService.getMenuByPgmId("W_SZX0YM");
        if (menuDto == null) {
            menuDto = menuService.getMenuByPgmId("w_szx0ym");
        }
        String fullpgm2 = (menuDto != null && menuDto.getFullpgm2() != null)
                ? menuDto.getFullpgm2()
                : "사무관리 > 코드관리 > 기본(종목)정보 > 년월관리";

        model.addAttribute("fullpgm2", fullpgm2);
        model.addAttribute("corpGr", corpGr);

        return "views/codemanagement/w_szx0ym";
    }

    @GetMapping("/api/codemanagement/szx0ym/master")
    @ResponseBody
    public List<Szx0ymMasterDto> getMasterList() {
        return szx0ymService.getMasterList();
    }

    @GetMapping("/api/codemanagement/szx0ym/detail")
    @ResponseBody
    public List<Szx0ymDetailDto> getDetailList(@RequestParam("ymdGb") String ymdGb) {
        return szx0ymService.getDetailList(ymdGb);
    }

    @PostMapping("/api/codemanagement/szx0ym/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@RequestBody Szx0ymSaveRequestDto request) {
        Map<String, Object> res = new HashMap<>();
        try {
            int savedCount = szx0ymService.save(request);
            res.put("success", true);
            res.put("savedCount", savedCount);
            res.put("message", "저장이 완료되었습니다.");
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException e) {
            res.put("success", false);
            res.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        } catch (Exception e) {
            log.error("W_SZX0YM 저장 실패", e);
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
