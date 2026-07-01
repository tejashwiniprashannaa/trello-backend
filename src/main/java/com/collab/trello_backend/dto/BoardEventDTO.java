package com.collab.trello_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoardEventDTO {
    private String action; // "MOVE" or "CREATE"
    
    // Fields for Moving
    private Long cardId;
    private Long targetColumnId;
    private Integer newPosition;
    
    // Fields for Creating
    private String title;
    private String description;
}