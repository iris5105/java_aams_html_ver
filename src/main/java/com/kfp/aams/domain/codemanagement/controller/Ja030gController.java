package com.kfp.aams.domain.codemanagement.controller;

import com.kfp.aams.domain.codemanagement.dto.Ja030gDetailDto;
import com.kfp.aams.domain.codemanagement.dto.Ja030gMasterDto;
import com.kfp.aams.domain.codemanagement.dto.Ja030gSaveRequestDto;
import com.kfp.aams.domain.codemanagement.service.Ja030gService;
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
 * W_JA030G (유동자산 종목정보 관리) 컨트롤러
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class Ja030gController {

    private final Ja030gService ja030gService;
    private final MenuService menuService;

    @GetMapping({"/views/w_ja030g", "/views/codemanagement/w_ja030g"})
    public String view(@AuthenticationPrincipal Object principalObj,
                       @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                       @RequestParam(name = "ymd", required = false) String paramYmd,
                       @RequestParam(name = "dddw", required = false) String paramDddw,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       @CookieValue(name = "corpGr", required = false) String cookieCorpGr,
                       Model model) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        String workDate = ja030gService.getWorkDate(corpGr);
        String initialYmd = (paramYmd != null && !paramYmd.isBlank()) ? paramYmd.trim() : workDate;

        var menuDto = menuService.getMenuByPgmId("W_JA030G");
        if (menuDto == null) {
            menuDto = menuService.getMenuByPgmId("w_ja030g");
        }
        String fullpgm2 = (menuDto != null && menuDto.getFullpgm2() != null)
                ? menuDto.getFullpgm2()
                : "사무관리 > 코드관리 > 기본(종목)정보 > 유동자산 종목정보 관리";

        model.addAttribute("fullpgm2", fullpgm2);
        model.addAttribute("corpGr", corpGr);
        model.addAttribute("initialYmd", initialYmd);
        model.addAttribute("ymd", initialYmd);
        model.addAttribute("dddw", paramDddw);

        return "views/codemanagement/w_ja030g";
    }

    @GetMapping("/api/codemanagement/ja030g/master")
    @ResponseBody
    public List<Ja030gMasterDto> getMasterList(@AuthenticationPrincipal Object principalObj,
                                               @RequestParam(name = "corpGr", required = false) String paramCorpGr,
                                               @RequestParam(name = "ymd", required = false) @DateTimeFormat(pattern = "yyyy-MM-dd", fallbackPatterns = {"yyyyMMdd", "yyyy.MM.dd"}) LocalDate ymd,
                                               @RequestParam(name = "cashCd", required = false) String cashCd,
                                               @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                               @CookieValue(name = "corpGr", required = false) String cookieCorpGr) {
        UserPrincipal principal = (principalObj instanceof UserPrincipal p) ? p : null;
        String corpGr = resolveCorpGr(paramCorpGr, savedCorpGr, cookieCorpGr, principal);
        if (corpGr == null || corpGr.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "회사그룹 정보가 누락되었습니다.");
        }
        if (ymd == null) {
            return Collections.emptyList();
        }
        return ja030gService.getMasterList(corpGr, cashCd, ymd);
    }

    @GetMapping("/api/codemanagement/ja030g/detail")
    @ResponseBody
    public List<Ja030gDetailDto> getDetailList(@AuthenticationPrincipal Object principalObj,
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
        return ja030gService.getDetailList(corpGr, jmCd, nowNo);
    }

    @PostMapping("/api/codemanagement/ja030g/generate-interest")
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
            ja030gService.generatePeriodInterest(corpGr, jmCd);
            response.put("success", true);
            response.put("message", "구간이자가 정상적으로 생성되었습니다.");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Failed to generate period interest for ja030g", e);
            response.put("success", false);
            response.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    @PostMapping("/api/codemanagement/ja030g/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal Object principalObj,
                                                    @RequestBody Ja030gSaveRequestDto requestDto,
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
            ja030gService.save(requestDto, userId);

            response.put("success", true);
            response.put("message", "저장이 완료되었습니다.");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Failed to save ja030g", e);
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
