package com.example.subastabackend.repository;
import com.example.subastabackend.domain.Subasta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface SubastaJpaRepository extends JpaRepository<Subasta, Long> {

    @Override
    Optional<Subasta> findById(Long id);
}
