package com.re.hackathong.ss9service.controller;

import com.re.hackathong.ss9service.dto.WarehouseKeeperCreateRequest;
import com.re.hackathong.ss9service.entity.WarehouseKeeper;
import com.re.hackathong.ss9service.repository.WarehouseKeeperRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
@Slf4j
public class WarehouseKeeperController {

    private final WarehouseKeeperRepository keeperRepository;

    @PostMapping
    public ResponseEntity<WarehouseKeeper> createKeeper(
            @Valid @RequestBody WarehouseKeeperCreateRequest request
    ) {
        try {
            WarehouseKeeper keeper = WarehouseKeeper.builder()
                .fullName(request.getFullName())
                .staffCode(request.getStaffCode())
                .build();

            WarehouseKeeper saved = keeperRepository.save(keeper);
            log.info("Tạo nhân viên kho mới thành công: StaffCode={}, FullName={}",
                saved.getStaffCode(), saved.getFullName());

            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            log.error("Lỗi khi tạo nhân viên kho", e);
            throw e;
        }
    }
}

