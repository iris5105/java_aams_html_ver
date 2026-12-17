package com.kfp.aams.domain.codemanagement.controller;

import com.kfp.aams.domain.codemanagement.dto.Ja990eSaveRequestDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT1DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT1MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT2DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT2MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990eT3Dto;
import com.kfp.aams.domain.codemanagement.service.Ja990eService;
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
 * W_JA990E (계정과목 및 보고서별 계정 등록) 컨트롤러
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class Ja990eController {

    private final Ja990eService ja990eService;
    private final MenuService menuService;

    @GetMapping({"/views/w_ja990e", "/views/codemanagement/w_ja990e"})
    public String view(@AuthenticationPrincipal Object principalObj,
                       @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                       Model model) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        var menuDto = menuService.getMenuByPgmId("W_JA990E");
        if (menuDto == null) {
            menuDto = menuService.getMenuByPgmId("w_ja990e");
        }
        String fullpgm2 = (menuDto != null && menuDto.getFullpgm2() != null)
                ? menuDto.getFullpgm2()
                : "사무관리 > 코드관리 > 기본(종목)정보 > 계정과목 및 보고서별 계정 등록";

        model.addAttribute("fullpgm2", fullpgm2);
        model.addAttribute("corpGr", corpGr);

        return "views/codemanagement/w_ja990e";
    }

    @GetMapping("/api/codemanagement/ja990e/t1/master")
    @ResponseBody
    public List<Ja990eT1MasterDto> getT1Master() {
        return ja990eService.getT1MasterList();
    }

    @GetMapping("/api/codemanagement/ja990e/t1/detail")
    @ResponseBody
    public List<Ja990eT1DetailDto> getT1Detail(@RequestParam("gwamok") String gwamok) {
        return ja990eService.getT1DetailList(gwamok);
    }

    @GetMapping("/api/codemanagement/ja990e/t1/rebuild-sum")
    @ResponseBody
    public List<Ja990eT1DetailDto> rebuildSum(@RequestParam("gwamok") String gwamok) {
        return ja990eService.buildRebuildSumList(gwamok);
    }

    @GetMapping("/api/codemanagement/ja990e/t2/master")
    @ResponseBody
    public List<Ja990eT2MasterDto> getT2Master() {
        return ja990eService.getT2MasterList();
    }

    @GetMapping("/api/codemanagement/ja990e/t2/detail")
    @ResponseBody
    public List<Ja990eT2DetailDto> getT2Detail(@RequestParam("pgmId") String pgmId) {
        return ja990eService.getT2DetailList(pgmId);
    }

    @GetMapping("/api/codemanagement/ja990e/t3/list")
    @ResponseBody
    public List<Ja990eT3Dto> getT3List() {
        return ja990eService.getT3List();
    }

    @PostMapping("/api/codemanagement/ja990e/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@RequestBody Ja990eSaveRequestDto request) {
        Map<String, Object> res = new HashMap<>();
        try {
            int savedCount = ja990eService.save(request);
            res.put("success", true);
            res.put("savedCount", savedCount);
            res.put("message", "저장이 완료되었습니다.");
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException e) {
            res.put("success", false);
            res.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        } catch (Exception e) {
            log.error("W_JA990E 저장 실패", e);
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
