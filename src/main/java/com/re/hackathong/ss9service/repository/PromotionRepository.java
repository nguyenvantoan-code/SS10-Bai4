package com.re.hackathong.ss9service.repository;

import com.re.hackathong.ss9service.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {

    /**
     * Tìm khuyến mãi theo mã code
     */
    Optional<Promotion> findByCode(String code);
}

