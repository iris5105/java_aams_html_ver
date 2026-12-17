package com.kfp.aams.domain.codemanagement.repository;

import com.kfp.aams.domain.codemanagement.entity.Ksdcode;
import com.kfp.aams.domain.codemanagement.entity.KsdcodeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KsdcodeRepository extends JpaRepository<Ksdcode, KsdcodeId> {
}
