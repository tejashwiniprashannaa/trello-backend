package com.collab.trello_backend.repository;

import com.collab.trello_backend.model.TaskColumn;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskColumnRepository extends JpaRepository<TaskColumn, Long> {}