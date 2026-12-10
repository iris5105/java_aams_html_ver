package com.kfp.aams.domain.codemanagement.controller;

import com.kfp.aams.domain.codemanagement.dto.Ja990hBondDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hBondTypeDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hDangaDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hPeriodDto;
import com.kfp.aams.domain.codemanagement.dto.Ja990hSaveRequestDto;
import com.kfp.aams.domain.codemanagement.service.Ja990hService;
import com.kfp.aams.domain.subscriptionrights.entity.Scm0cjKap;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * W_JA990H (채권 종목관리) 컨트롤러
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class Ja990hController {

    private final Ja990hService ja990hService;
    private final MenuService menuService;

    @GetMapping({"/views/w_ja990h", "/views/codemanagement/w_ja990h"})
    public String view(@AuthenticationPrincipal Object principalObj,
                       @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                       @RequestParam(name = "bondAttr", required = false) String paramBondAttr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                       Model model) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        String workDate = ja990hService.getWorkDate(corpGr);

        var menuDto = menuService.getMenuByPgmId("W_JA990H");
        if (menuDto == null) {
            menuDto = menuService.getMenuByPgmId("w_ja990h");
        }
        String fullpgm2 = (menuDto != null && menuDto.getFullpgm2() != null)
                ? menuDto.getFullpgm2()
                : "사무관리 > 코드관리 > 기본(종목)정보 > 채권 종목관리";

        model.addAttribute("fullpgm2", fullpgm2);
        model.addAttribute("corpGr", corpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("initialYmd", workDate);
        model.addAttribute("ymd", workDate);
        model.addAttribute("bondAttr", (paramBondAttr != null && !paramBondAttr.isBlank()) ? paramBondAttr.trim() : "1");

        return "views/codemanagement/w_ja990h";
    }

    @GetMapping("/api/codemanagement/ja990h/bonds")
    @ResponseBody
    public List<Ja990hBondDto> getBondList(@AuthenticationPrincipal Object principalObj,
                                           @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                           @RequestParam(name = "bondAttr", required = false) String bondAttr,
                                           @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                           @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        if (bondAttr == null || bondAttr.isBlank()) {
            return Collections.emptyList();
        }
        return ja990hService.getBondList(corpGr, bondAttr);
    }

    @GetMapping("/api/codemanagement/ja990h/periods")
    @ResponseBody
    public List<Ja990hPeriodDto> getPeriodList(@AuthenticationPrincipal Object principalObj,
                                               @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                               @RequestParam(name = "jmCd", required = false) String jmCd,
                                               @RequestParam(name = "nowNo", required = false) BigDecimal nowNo,
                                               @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                               @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        if (jmCd == null || jmCd.isBlank()) {
            return Collections.emptyList();
        }
        return ja990hService.getPeriodList(corpGr, jmCd, nowNo);
    }

    @GetMapping("/api/codemanagement/ja990h/bond-types")
    @ResponseBody
    public List<Ja990hBondTypeDto> getBondTypes(@RequestParam(name = "bondAttr", required = false) String bondAttr) {
        if (bondAttr == null || bondAttr.isBlank()) {
            return Collections.emptyList();
        }
        return ja990hService.getBondTypes(bondAttr);
    }

    @GetMapping("/api/codemanagement/ja990h/bond-type-dddw")
    @ResponseBody
    public List<Map<String, Object>> getBondTypeDddw(@RequestParam(name = "bondAttr", required = false) String bondAttr) {
        if (bondAttr == null || bondAttr.isBlank()) {
            return Collections.emptyList();
        }
        return ja990hService.getBondTypeDddw(bondAttr);
    }

    @GetMapping("/api/codemanagement/ja990h/kap")
    @ResponseBody
    public ResponseEntity<Scm0cjKap> getKapBond(@RequestParam(name = "asCjCd", required = false) String asCjCd) {
        Scm0cjKap kap = ja990hService.getKapBondInfo(asCjCd);
        if (kap == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(kap);
    }

    @GetMapping("/api/codemanagement/ja990h/danga")
    @ResponseBody
    public Ja990hDangaDto getDangaSim(@AuthenticationPrincipal Object principalObj,
                                      @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                      @RequestParam(name = "ymd", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd", fallbackPatterns = {"yyyyMMdd", "yyyy.MM.dd"}) LocalDate ymd,
                                      @RequestParam(name = "jmCd", required = false) String jmCd,
                                      @RequestParam(name = "aekm", required = false) BigDecimal aekm,
                                      @RequestParam(name = "danga", required = false) BigDecimal danga,
                                      @RequestParam(name = "aek", required = false) BigDecimal aek,
                                      @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                      @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        LocalDate targetYmd = (ymd != null) ? ymd : LocalDate.parse(ja990hService.getWorkDate(corpGr));
        return ja990hService.calcBondDanga(corpGr, targetYmd, jmCd, aekm, danga, aek);
    }

    @PostMapping("/api/codemanagement/ja990h/generate-interest")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> generatePeriodInterest(@AuthenticationPrincipal Object principalObj,
                                                                      @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                                                      @RequestParam(name = "jmCd", required = false) String jmCd,
                                                                      @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                                      @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        Map<String, Object> response = new HashMap<>();
        try {
            if (corpGr == null || corpGr.isBlank()) {
                response.put("success", false);
                response.put("message", "회사그룹 정보가 누락되었습니다.");
                return ResponseEntity.badRequest().body(response);
            }
            ja990hService.generatePeriodInterest(corpGr, jmCd);
            response.put("success", true);
            response.put("message", "구간이자가 정상적으로 생성되었습니다.");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Failed to generate period interest for ja990h", e);
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/api/codemanagement/ja990h/create-api-bond")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> createApiBond(@AuthenticationPrincipal Object principalObj,
                                                             @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                                             @RequestParam(name = "jmCd", required = false) String jmCd,
                                                             @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                             @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);

        Map<String, Object> response = new HashMap<>();
        try {
            if (corpGr == null || corpGr.isBlank()) {
                response.put("success", false);
                response.put("message", "회사그룹 정보가 누락되었습니다.");
                return ResponseEntity.badRequest().body(response);
            }
            ja990hService.createApiBond(corpGr, jmCd);
            response.put("success", true);
            response.put("message", "종목생성 정상처리되었습니다.");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Failed to create API bond for ja990h", e);
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/api/codemanagement/ja990h/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal Object principalObj,
                                                    @RequestBody Ja990hSaveRequestDto requestDto,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(requestDto != null ? requestDto.getCorpGr() : null, savedCorpGr, cookieCorpGr, principal);

        Map<String, Object> response = new HashMap<>();
        try {
            if (corpGr == null || corpGr.isBlank()) {
                response.put("success", false);
                response.put("message", "회사그룹 정보가 누락되었습니다.");
                return ResponseEntity.badRequest().body(response);
            }
            if (requestDto == null) {
                response.put("success", false);
                response.put("message", "저장할 데이터가 없습니다.");
                return ResponseEntity.badRequest().body(response);
            }
            requestDto.setCorpGr(corpGr.trim());
            String userId = (principal != null) ? principal.getUserId() : null;
            ja990hService.save(requestDto, userId);

            response.put("success", true);
            response.put("message", "저장이 완료되었습니다.");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Failed to save ja990h", e);
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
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
        if (principal != null && principal.getCorpGr() != null && !principal.getCorpGr().isBlank()) {
            return principal.getCorpGr().trim();
        }
        return null;
    }
}
