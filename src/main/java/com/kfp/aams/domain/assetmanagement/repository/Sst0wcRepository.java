package com.kfp.aams.domain.assetmanagement.repository;

import com.kfp.aams.domain.assetmanagement.entity.Sst0wc;
import com.kfp.aams.domain.assetmanagement.entity.Sst0wcId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface Sst0wcRepository extends JpaRepository<Sst0wc, Sst0wcId> {

    boolean existsByCorpGrAndTrYmdAndTrCdAndFundCdAndTrSeqNoAndCurrency(
            String corpGr, LocalDate trYmd, String trCd, String fundCd, Integer trSeqNo, String currency);
}
