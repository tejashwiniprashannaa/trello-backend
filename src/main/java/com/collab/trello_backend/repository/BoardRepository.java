package com.collab.trello_backend.repository;

import com.collab.trello_backend.model.Board;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<Board, Long> {}