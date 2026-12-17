package com.kfp.aams.domain.foreignassetmanagement.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.foreignassetmanagement.dto.Ja036Dto;
import com.kfp.aams.domain.foreignassetmanagement.dto.Ja036GuganDto;
import com.kfp.aams.domain.foreignassetmanagement.service.Ja036Service;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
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

import java.util.List;
import java.util.Map;

/**
 * W_JA036 외화 채권 종목등록 및 구간이자 관리 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja036Controller {

    private final Ja036Service service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja036", "/views/foreignassetmanagement/w_ja036"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        var menu = menuService.getMenuByPgmId("W_JA036");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "사무관리 > 외화자산운용 > 외화 종목 및 권리관리 > 외화채권 종목등록");
        return "views/foreignassetmanagement/w_ja036";
    }

    @GetMapping("/api/foreignassetmanagement/ja036/list")
    @ResponseBody
    public List<Ja036Dto> list(@AuthenticationPrincipal UserPrincipal principal,
                               @RequestParam(required = false) String corpGr,
                               @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getList(resolveCorpGr(principal, corpGr, savedCorpGr));
    }

    @PostMapping("/api/foreignassetmanagement/ja036/save")
    @ResponseBody
    public Map<String, Object> save(@AuthenticationPrincipal UserPrincipal principal,
                                    @RequestParam(required = false) String corpGr,
                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                    @RequestBody List<Ja036Dto> items) {
        int savedCount = service.saveAll(resolveCorpGr(principal, corpGr, savedCorpGr), items);
        return Map.of("success", true, "savedCount", savedCount);
    }

    @GetMapping("/api/foreignassetmanagement/ja036/gugan-list")
    @ResponseBody
    public List<Ja036GuganDto> guganList(@AuthenticationPrincipal UserPrincipal principal,
                                         @RequestParam(required = false) String corpGr,
                                         @RequestParam String jmCd,
                                         @RequestParam(required = false) Integer nowNo,
                                         @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getGuganList(resolveCorpGr(principal, corpGr, savedCorpGr), jmCd, nowNo);
    }

    @PostMapping("/api/foreignassetmanagement/ja036/gugan-save")
    @ResponseBody
    public Map<String, Object> guganSave(@AuthenticationPrincipal UserPrincipal principal,
                                         @RequestParam(required = false) String corpGr,
                                         @RequestParam String jmCd,
                                         @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                         @RequestBody List<Ja036GuganDto> items) {
        String userId = principal != null ? principal.getUsername() : "system";
        int savedCount = service.saveGuganAll(resolveCorpGr(principal, corpGr, savedCorpGr), jmCd, userId, items);
        return Map.of("success", true, "savedCount", savedCount);
    }

    @PostMapping("/api/foreignassetmanagement/ja036/generate-gugan")
    @ResponseBody
    public Map<String, Object> generateGugan(@AuthenticationPrincipal UserPrincipal principal,
                                             @RequestParam(required = false) String corpGr,
                                             @RequestParam(required = false) String ymd,
                                             @RequestParam String jmCd,
                                             @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String targetYmd = (ymd != null && !ymd.isBlank()) ? ymd : workDateService.getWorkDateOrDefault(resolvedCorpGr);
        service.generateGugan(resolvedCorpGr, targetYmd, jmCd);
        return Map.of("success", true);
    }

    @GetMapping("/api/foreignassetmanagement/ja036/nation-currency")
    @ResponseBody
    public Map<String, String> nationCurrency(@RequestParam String nationCd) {
        return Map.of("currency", service.getCurrencyByNation(nationCd));
    }

    @GetMapping("/api/foreignassetmanagement/ja036/calc-days")
    @ResponseBody
    public Map<String, Integer> calcDays(@RequestParam String bfYmd,
                                         @RequestParam String afYmd,
                                         @RequestParam(required = false, defaultValue = "1") String daysCalcGb,
                                         @RequestParam(required = false) String ijaDcf) {
        Integer days = service.calcDays(bfYmd, afYmd, daysCalcGb, ijaDcf);
        return Map.of("days", days != null ? days : 0);
    }

    private String resolveCorpGr(UserPrincipal principal, String requestCorpGr, String savedCorpGr) {
        if (principal == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        if ("Y".equalsIgnoreCase(principal.getAdminYn())) {
            if (requestCorpGr != null && !requestCorpGr.isBlank()) return requestCorpGr.trim();
            if (savedCorpGr != null && !savedCorpGr.isBlank()) return savedCorpGr.trim();
        }
        return principal.getCorpGr() != null ? principal.getCorpGr().trim() : "";
    }
}
