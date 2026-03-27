package com.languageiaapp.dev.repository;

import com.languageiaapp.dev.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}

