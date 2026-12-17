package com.kfp.aams.domain.differentialprofit.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.differentialprofit.dto.Skku051Dto;
import com.kfp.aams.domain.differentialprofit.dto.Skku051SaveRequestDto;
import com.kfp.aams.domain.differentialprofit.service.Skku051Service;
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
 * W_SKKU051 손익차등 종목별 상세현황 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Skku051Controller {

    private final Skku051Service service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_skku051", "/views/differentialprofit/w_skku051"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        var menu = menuService.getMenuByPgmId("W_SKKU051");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("ymd", workDate);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "손익차등 > 손익차등 종목별 상세현황");
        return "views/differentialprofit/w_skku051";
    }

    @GetMapping("/api/differentialprofit/skku051/list")
    @ResponseBody
    public List<Skku051Dto> list(@AuthenticationPrincipal UserPrincipal principal,
                                 @RequestParam(required = false) String corpGr,
                                 @RequestParam String mcCode,
                                 @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getList(resolveCorpGr(principal, corpGr, savedCorpGr), mcCode);
    }

    @PostMapping("/api/differentialprofit/skku051/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal UserPrincipal principal,
                                                    @RequestBody Skku051SaveRequestDto req,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        String resolvedCorpGr = resolveCorpGr(principal, req != null ? req.getCorpGr() : null, savedCorpGr);
        boolean shouldReload = service.save(req, resolvedCorpGr);
        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "저장되었습니다.",
                "reload", shouldReload
        ));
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
