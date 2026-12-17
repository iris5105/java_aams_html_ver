package com.kfp.aams.domain.usportfoliomodel.repository;

import com.kfp.aams.domain.usportfoliomodel.entity.SrsCd;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SrsCdRepository extends JpaRepository<SrsCd, String> {

    List<SrsCd> findAllByOrderByWeekAscStkprcAsc();

    List<SrsCd> findByIsinCdContainingOrderByWeekAscStkprcAsc(String isinCd);
}
