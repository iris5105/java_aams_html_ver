package com.kfp.aams.domain.usportfoliomodel.repository;

import com.kfp.aams.domain.usportfoliomodel.entity.Szx0gr;
import com.kfp.aams.domain.usportfoliomodel.entity.Szx0grId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Szx0grRepository extends JpaRepository<Szx0gr, Szx0grId> {

    Optional<Szx0gr> findFirstByGrCdAndSebuCd(String grCd, String sebuCd);

    List<Szx0gr> findByGrCdAndSebuCdNotOrderBySebuCdAsc(String grCd, String sebuCd);
}
