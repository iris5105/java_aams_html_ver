package com.kfp.aams.domain.dailyadvisory.repository;

import com.kfp.aams.domain.dailyadvisory.entity.Szm0gi;
import com.kfp.aams.domain.dailyadvisory.entity.Szm0giId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Szm0giRepository extends JpaRepository<Szm0gi, Szm0giId> {

    List<Szm0gi> findByCorpGrAndFundCdOrderByBfGyulYmdDesc(String corpGr, String fundCd);
}
