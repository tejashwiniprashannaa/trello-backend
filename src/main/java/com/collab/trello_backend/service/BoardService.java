package com.collab.trello_backend.service;

import com.collab.trello_backend.model.TaskCard;
import com.collab.trello_backend.model.TaskColumn;
import com.collab.trello_backend.repository.TaskCardRepository;
import com.collab.trello_backend.repository.TaskColumnRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BoardService {

    private final TaskColumnRepository columnRepository;
    private final TaskCardRepository cardRepository;

    public BoardService(TaskColumnRepository columnRepository, TaskCardRepository cardRepository) {
        this.columnRepository = columnRepository;
        this.cardRepository = cardRepository;
    }

    @Transactional
    public TaskCard createCardInColumn(Long columnId, String title, int positionOrder) {
        TaskColumn column = columnRepository.findById(columnId)
                .orElseThrow(() -> new IllegalArgumentException("Column not found: " + columnId));

        TaskCard card = new TaskCard();
        card.setTitle(title);
        card.setDescription("Click to add details...");
        card.setPositionOrder(positionOrder);
        card.setColumn(column);

        return cardRepository.save(card);
    }

    @Transactional
    public void moveCard(Long cardId, Long targetColumnId, int newPosition) {
        TaskCard card = cardRepository.findById(cardId)
                .orElseThrow(() -> new IllegalArgumentException("Card not found: " + cardId));
        
        TaskColumn targetColumn = columnRepository.findById(targetColumnId)
                .orElseThrow(() -> new IllegalArgumentException("Column not found: " + targetColumnId));

        card.setColumn(targetColumn);
        card.setPositionOrder(newPosition);
        cardRepository.save(card);
    }
    @Transactional
public TaskCard updateCardDescription(Long cardId, String description) {
    TaskCard card = cardRepository.findById(cardId)
            .orElseThrow(() -> new IllegalArgumentException("Card not found: " + cardId));
    
    card.setDescription(description);
    return cardRepository.save(card); // Returns the updated entity
}
}