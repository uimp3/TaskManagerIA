package com.languageiaapp.dev.repository;

import com.languageiaapp.dev.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, Long> {

	List<Task> findByUser_IdOrderByCreatedAtDesc(UUID userId);
}

