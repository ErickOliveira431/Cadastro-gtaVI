package com.dt2.gtavi.Repository;

import com.dt2.gtavi.Entities.Carro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarroRepository extends JpaRepository<Carro, Integer> {
}