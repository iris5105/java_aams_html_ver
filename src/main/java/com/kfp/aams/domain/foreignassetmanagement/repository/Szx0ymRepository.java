package com.kfp.aams.domain.foreignassetmanagement.repository;

import com.kfp.aams.domain.foreignassetmanagement.entity.Szx0ym;
import com.kfp.aams.domain.foreignassetmanagement.entity.Szx0ymId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Szx0ymRepository extends JpaRepository<Szx0ym, Szx0ymId> {

    Optional<Szx0ym> findFirstByYmdGbAndYmdId(String ymdGb, String ymdId);
}
