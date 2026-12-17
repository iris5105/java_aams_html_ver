package com.kfp.aams.domain.codemanagement.controller;

import com.kfp.aams.domain.codemanagement.dto.Ja990aSaveRequestDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT1DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT1MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT2DetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT2MasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990aT3Dto;
import com.kfp.aams.domain.codemanagement.service.Ja990aService;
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
 * W_JA990A (그룹(RD)/업종코드) 컨트롤러
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class Ja990aController {

    private final Ja990aService ja990aService;
    private final MenuService menuService;

    @GetMapping({"/views/w_ja990a", "/views/codemanagement/w_ja990a"})
    public String view(@AuthenticationPrincipal Object principalObj,
                       @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                       Model model) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        var menuDto = menuService.getMenuByPgmId("W_JA990A");
        if (menuDto == null) {
            menuDto = menuService.getMenuByPgmId("w_ja990a");
        }
        String fullpgm2 = (menuDto != null && menuDto.getFullpgm2() != null)
                ? menuDto.getFullpgm2()
                : "사무관리 > 코드관리 > 기본(종목)정보 > 그룹(RD)/업종코드";

        model.addAttribute("fullpgm2", fullpgm2);
        model.addAttribute("corpGr", corpGr);

        return "views/codemanagement/w_ja990a";
    }

    @GetMapping("/api/codemanagement/ja990a/t1/master")
    @ResponseBody
    public List<Ja990aT1MasterDto> getT1Master() {
        return ja990aService.getT1MasterList();
    }

    @GetMapping("/api/codemanagement/ja990a/t1/detail")
    @ResponseBody
    public List<Ja990aT1DetailDto> getT1Detail(@RequestParam("grCd") String grCd) {
        return ja990aService.getT1DetailList(grCd);
    }

    @GetMapping("/api/codemanagement/ja990a/t2/master")
    @ResponseBody
    public List<Ja990aT2MasterDto> getT2Master() {
        return ja990aService.getT2MasterList();
    }

    @GetMapping("/api/codemanagement/ja990a/t2/detail")
    @ResponseBody
    public List<Ja990aT2DetailDto> getT2Detail(@RequestParam("grCd") String grCd) {
        return ja990aService.getT2DetailList(grCd);
    }

    @GetMapping("/api/codemanagement/ja990a/t3/list")
    @ResponseBody
    public List<Ja990aT3Dto> getT3List() {
        return ja990aService.getT3List();
    }

    @GetMapping("/api/codemanagement/ja990a/fund-name")
    @ResponseBody
    public Map<String, Object> getFundName(@RequestParam("corpGr") String corpGr,
                                           @RequestParam("fundCd") String fundCd) {
        String fundNm = ja990aService.getFundName(corpGr, fundCd);
        Map<String, Object> res = new HashMap<>();
        res.put("fundNm", fundNm != null ? fundNm : "");
        return res;
    }

    @PostMapping("/api/codemanagement/ja990a/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@RequestBody Ja990aSaveRequestDto request) {
        Map<String, Object> res = new HashMap<>();
        try {
            int savedCount = ja990aService.save(request);
            res.put("success", true);
            res.put("savedCount", savedCount);
            res.put("message", "저장이 완료되었습니다.");
            return ResponseEntity.ok(res);
        } catch (IllegalArgumentException e) {
            res.put("success", false);
            res.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(res);
        } catch (Exception e) {
            log.error("W_JA990A 저장 실패", e);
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
