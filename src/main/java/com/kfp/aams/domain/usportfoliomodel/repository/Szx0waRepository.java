package com.kfp.aams.domain.usportfoliomodel.repository;

import com.kfp.aams.domain.usportfoliomodel.entity.Szx0wa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Szx0waRepository extends JpaRepository<Szx0wa, String> {

    Optional<Szx0wa> findFirstByNationCd(String nationCd);

    Optional<Szx0wa> findFirstByCurrency(String currency);
}
