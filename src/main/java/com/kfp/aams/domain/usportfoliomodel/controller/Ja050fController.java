package com.kfp.aams.domain.usportfoliomodel.controller;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja050fDetailDto;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja050fMasterDto;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja050fSaveRequestDto;
import com.kfp.aams.domain.usportfoliomodel.service.Ja050fService;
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
 * W_JA050F 점검그룹 및 점검구분 관리 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja050fController {

    private final Ja050fService service;
    private final MenuService menuService;

    @GetMapping({"/views/w_ja050f", "/views/usportfoliomodel/w_ja050f", "/views/ledgerinquiry/w_ja050f", "/views/codemanagement/w_ja050f"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        var menu = menuService.getMenuByPgmId("W_JA050F");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "US Portfolio Model > 점검그룹/구분 관리");
        return "views/ledgerinquiry/w_ja050f";
    }

    @GetMapping("/api/usportfoliomodel/ja050f/master")
    @ResponseBody
    public List<Ja050fMasterDto> master() {
        return service.getMasterList();
    }

    @GetMapping("/api/usportfoliomodel/ja050f/detail")
    @ResponseBody
    public List<Ja050fDetailDto> detail(@RequestParam String chkNo) {
        return service.getDetailList(chkNo);
    }

    @PostMapping("/api/usportfoliomodel/ja050f/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@RequestBody Ja050fSaveRequestDto req) {
        service.save(req);
        return ResponseEntity.ok(Map.of("success", true, "message", "저장되었습니다."));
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
