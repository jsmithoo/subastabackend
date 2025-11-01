package com.example.subastabackend.repository;

import com.example.subastabackend.domain.Puja;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PujaJpaRepository extends JpaRepository<Puja, Long> {

    Optional<Puja> findById (Long id);

}
