package com.kfp.aams.domain.foreignassetmanagement.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.foreignassetmanagement.dto.Ja035Dto;
import com.kfp.aams.domain.foreignassetmanagement.service.Ja035Service;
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
 * W_JA035 외화 파생/선물/옵션 종목등록 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja035Controller {

    private final Ja035Service service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja035", "/views/foreignassetmanagement/w_ja035"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        var menu = menuService.getMenuByPgmId("W_JA035");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "사무관리 > 외화자산운용 > 외화 종목 및 권리관리 > 해외 파생/선물/옵션 종목등록");
        return "views/foreignassetmanagement/w_ja035";
    }

    @GetMapping("/api/foreignassetmanagement/ja035/list")
    @ResponseBody
    public List<Ja035Dto> list(@AuthenticationPrincipal UserPrincipal principal,
                               @RequestParam(required = false) String corpGr,
                               @RequestParam(required = false, defaultValue = "9") String jasanGb,
                               @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getList(resolveCorpGr(principal, corpGr, savedCorpGr), jasanGb);
    }

    @GetMapping("/api/foreignassetmanagement/ja035/page")
    @ResponseBody
    public Map<String, Object> page(@AuthenticationPrincipal UserPrincipal principal,
                                    @RequestParam(required = false) String corpGr,
                                    @RequestParam(required = false, defaultValue = "9") String jasanGb,
                                    @RequestParam(required = false) String keyword,
                                    @RequestParam(required = false, defaultValue = "1") int page,
                                    @RequestParam(required = false, defaultValue = "200") int size,
                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr) {
        return service.getPage(resolveCorpGr(principal, corpGr, savedCorpGr), jasanGb, keyword, page, size);
    }

    @PostMapping("/api/foreignassetmanagement/ja035/save")
    @ResponseBody
    public Map<String, Object> save(@AuthenticationPrincipal UserPrincipal principal,
                                    @RequestParam(required = false) String corpGr,
                                    @RequestParam(required = false, defaultValue = "9") String jasanGb,
                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                    @RequestBody List<Ja035Dto> items) {
        int savedCount = service.saveAll(resolveCorpGr(principal, corpGr, savedCorpGr), jasanGb, items);
        return Map.of("success", true, "savedCount", savedCount);
    }

    @GetMapping("/api/foreignassetmanagement/ja035/nation-currency")
    @ResponseBody
    public Map<String, String> nationCurrency(@RequestParam String nationCd) {
        return Map.of("currency", service.getCurrencyByNation(nationCd));
    }

    @GetMapping("/api/foreignassetmanagement/ja035/currency-nation")
    @ResponseBody
    public Map<String, String> currencyNation(@RequestParam String currency) {
        return Map.of("nationCd", service.getNationByCurrency(currency));
    }

    @GetMapping("/api/foreignassetmanagement/ja035/exchange-info")
    @ResponseBody
    public Map<String, String> exchangeInfo(@RequestParam String stockGb) {
        return service.resolveExchangeInfo(stockGb);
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
