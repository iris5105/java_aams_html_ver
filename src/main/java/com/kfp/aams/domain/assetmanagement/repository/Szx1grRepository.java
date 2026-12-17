package com.kfp.aams.domain.assetmanagement.repository;

import com.kfp.aams.domain.assetmanagement.entity.Szx1gr;
import com.kfp.aams.domain.assetmanagement.entity.Szx1grId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Szx1grRepository extends JpaRepository<Szx1gr, Szx1grId> {
}
