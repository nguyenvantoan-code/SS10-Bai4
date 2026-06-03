package com.re.hackathong.ss9service.repository;

import com.re.hackathong.ss9service.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WarehouseKeeperRepository extends JpaRepository<WarehouseKeeper, Long> {
    
    Optional<WarehouseKeeper> findByStaffCode(String staffCode);
}

