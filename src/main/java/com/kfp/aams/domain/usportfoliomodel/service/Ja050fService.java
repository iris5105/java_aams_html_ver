package com.kfp.aams.domain.usportfoliomodel.service;

import com.kfp.aams.domain.usportfoliomodel.dto.Ja050fDetailDto;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja050fMasterDto;
import com.kfp.aams.domain.usportfoliomodel.dto.Ja050fSaveRequestDto;
import com.kfp.aams.domain.usportfoliomodel.mapper.Ja050fMapper;
import com.kfp.aams.domain.usportfoliomodel.repository.Szx0grRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * W_JA050F 점검그룹 및 점검구분 관리 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class Ja050fService {

    private final Ja050fMapper mapper;
    private final Szx0grRepository szx0grRepository;

    public List<Ja050fMasterDto> getMasterList() {
        return szx0grRepository.findByGrCdAndSebuCdNotOrderBySebuCdAsc("90", ".").stream()
                .map(e -> {
                    Ja050fMasterDto dto = new Ja050fMasterDto();
                    dto.setGrCd(e.getGrCd());
                    dto.setSebuCd(e.getSebuCd());
                    dto.setOrigSebuCd(e.getSebuCd());
                    dto.setSebuCdNm(e.getSebuCdNm());
                    return dto;
                })
                .toList();
    }

    public List<Ja050fDetailDto> getDetailList(String chkNo) {
        return mapper.selectDetailList(chkNo);
    }

    @Transactional
    public void save(Ja050fSaveRequestDto req) {
        if (req == null) return;

        if (req.getDetailRows() != null) {
            for (Ja050fDetailDto row : req.getDetailRows()) {
                if (row == null) continue;
                boolean isDeleted = Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus());
                boolean isNew = Boolean.TRUE.equals(row.getIsNew()) || "C".equalsIgnoreCase(row.getRowStatus());
                boolean isUpdated = Boolean.TRUE.equals(row.getIsUpdated()) || "U".equalsIgnoreCase(row.getRowStatus());

                if (isDeleted) {
                    if (!isNew) {
                        mapper.deleteDetail(row);
                    }
                } else if (isNew) {
                    mapper.insertDetail(row);
                } else if (isUpdated) {
                    mapper.updateDetail(row);
                }
            }
        }

        if (req.getMasterRows() != null) {
            for (Ja050fMasterDto row : req.getMasterRows()) {
                if (row == null) continue;
                if (row.getGrCd() == null || row.getGrCd().isBlank()) {
                    row.setGrCd("90");
                }
                boolean isDeleted = Boolean.TRUE.equals(row.getIsDeleted()) || "D".equalsIgnoreCase(row.getRowStatus());
                boolean isNew = Boolean.TRUE.equals(row.getIsNew()) || "C".equalsIgnoreCase(row.getRowStatus());
                boolean isUpdated = Boolean.TRUE.equals(row.getIsUpdated()) || "U".equalsIgnoreCase(row.getRowStatus());

                if (isDeleted) {
                    if (!isNew) {
                        mapper.deleteMaster(row);
                    }
                } else if (isNew) {
                    mapper.insertMaster(row);
                } else if (isUpdated) {
                    mapper.updateMaster(row);
                }
            }
        }
    }
}
