package com.re.hackathong.ss9service.repository;

import com.re.hackathong.ss9service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository
        extends JpaRepository<User, Long> {
}