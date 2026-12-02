package com.dt2.gtavi.Repository;

import com.dt2.gtavi.Entities.Missao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MissaoRepository extends JpaRepository<Missao, Integer> {
}