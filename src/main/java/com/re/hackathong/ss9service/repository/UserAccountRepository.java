package com.re.hackathong.ss9service.repository;

import com.re.hackathong.ss9service.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository
        extends JpaRepository<UserAccount, Long> {

    Optional<UserAccount> findByUserId(Long userId);
}