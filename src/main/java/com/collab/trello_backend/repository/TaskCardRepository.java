package com.collab.trello_backend.repository;

import com.collab.trello_backend.model.TaskCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskCardRepository extends JpaRepository<TaskCard, Long> {}