package com.kfp.aams.domain.usportfoliomodel.controller;

import com.kfp.aams.common.service.WorkDateService;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja060aDto;
import com.kfp.aams.domain.usportfoliomodel.service.Ja060aService;
import com.kfp.aams.menu.service.MenuService;
import com.kfp.aams.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * W_JA060A 명세서 주석/텍스트 관리 컨트롤러
 */
@Controller
@RequiredArgsConstructor
public class Ja060aController {

    private final Ja060aService service;
    private final MenuService menuService;
    private final WorkDateService workDateService;

    @GetMapping({"/views/w_ja060a", "/views/usportfoliomodel/w_ja060a", "/views/reportmanagement/w_ja060a", "/views/ledgerinquiry/w_ja060a"})
    public String view(@AuthenticationPrincipal UserPrincipal principal,
                       @RequestParam(required = false) String corpGr,
                       @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                       Model model) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        String workDate = workDateService.getWorkDateOrDefault(resolvedCorpGr);
        String fYmd = service.calcBungiYmd(workDate, -13);
        String tYmd = service.calcBungiYmd(workDate, -1);
        var menu = menuService.getMenuByPgmId("W_JA060A");

        model.addAttribute("corpGr", resolvedCorpGr);
        model.addAttribute("workDate", workDate);
        model.addAttribute("fYmd", fYmd);
        model.addAttribute("tYmd", tYmd);
        model.addAttribute("fullpgm2", menu != null ? menu.getFullpgm2() : "보고서 > 명세서 주석 관리");
        return "views/reportmanagement/w_ja060a";
    }

    @GetMapping("/api/usportfoliomodel/ja060a/list")
    @ResponseBody
    public List<Ja060aDto> list(@AuthenticationPrincipal UserPrincipal principal,
                                @RequestParam(required = false) String corpGr,
                                @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                @RequestParam String fYmd) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        return service.getList(resolvedCorpGr, fYmd);
    }

    @PostMapping("/api/usportfoliomodel/ja060a/save")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> save(@AuthenticationPrincipal UserPrincipal principal,
                                                    @RequestParam(required = false) String corpGr,
                                                    @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                    @RequestBody List<Ja060aDto> rows) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        Map<String, Object> result = new HashMap<>();
        try {
            int savedCount = service.saveAll(resolvedCorpGr, rows);
            result.put("success", true);
            result.put("savedCount", savedCount);
            result.put("message", "저장되었습니다.");
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        }
    }

    @PostMapping("/api/usportfoliomodel/ja060a/upload")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> upload(@AuthenticationPrincipal UserPrincipal principal,
                                                      @RequestParam(required = false) String corpGr,
                                                      @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                                      @RequestParam(defaultValue = "F") String fsGb,
                                                      @RequestParam String fsCd,
                                                      @RequestParam String ymd,
                                                      @RequestParam String textGb,
                                                      @RequestParam("file") MultipartFile file) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        Map<String, Object> result = new HashMap<>();
        try {
            if (file == null || file.isEmpty()) {
                throw new IllegalArgumentException("첨부할 파일을 선택해주세요.");
            }
            String origName = file.getOriginalFilename() != null ? file.getOriginalFilename() : "file.pdf";
            int dotIdx = origName.lastIndexOf('.');
            String ext = (dotIdx >= 0 && dotIdx < origName.length() - 1) ? origName.substring(dotIdx + 1) : "pdf";
            if (ext.length() > 4) ext = ext.substring(0, 4);

            service.uploadAttachment(resolvedCorpGr, fsGb, fsCd, ymd, textGb, ext.toLowerCase(), file.getBytes());
            result.put("success", true);
            result.put("loadExp", ext.toLowerCase());
            result.put("message", "파일이 첨부되었습니다.");
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("success", false);
            result.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(result);
        }
    }

    @GetMapping("/api/usportfoliomodel/ja060a/download")
    public ResponseEntity<byte[]> download(@AuthenticationPrincipal UserPrincipal principal,
                                           @RequestParam(required = false) String corpGr,
                                           @CookieValue(name = "savedCorpGr", required = false) String savedCorpGr,
                                           @RequestParam(defaultValue = "F") String fsGb,
                                           @RequestParam String fsCd,
                                           @RequestParam String ymd,
                                           @RequestParam String textGb) {
        String resolvedCorpGr = resolveCorpGr(principal, corpGr, savedCorpGr);
        Ja060aDto dto = service.getAttachment(resolvedCorpGr, fsGb, fsCd, ymd, textGb);
        if (dto == null || dto.getLoadFile() == null || dto.getLoadFile().length == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "첨부파일이 존재하지 않습니다.");
        }
        String ext = (dto.getLoadExp() != null && !dto.getLoadExp().isBlank()) ? dto.getLoadExp().trim() : "pdf";
        String fileName = fsCd + "_" + ymd + "." + ext;
        String encoded = URLEncoder.encode(fileName, StandardCharsets.UTF_8).replace("+", "%20");
        MediaType mediaType = "pdf".equalsIgnoreCase(ext) ? MediaType.APPLICATION_PDF : MediaType.APPLICATION_OCTET_STREAM;

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + encoded)
                .contentType(mediaType)
                .body(dto.getLoadFile());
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
