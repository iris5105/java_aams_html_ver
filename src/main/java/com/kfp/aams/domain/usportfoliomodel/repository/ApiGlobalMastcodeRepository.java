package com.kfp.aams.domain.usportfoliomodel.repository;

import com.kfp.aams.domain.usportfoliomodel.entity.ApiGlobalMastcode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApiGlobalMastcodeRepository extends JpaRepository<ApiGlobalMastcode, String> {

    boolean existsByRsym(String rsym);
}
