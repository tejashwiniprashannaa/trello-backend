package com.collab.trello_backend.controller;

import com.collab.trello_backend.dto.BoardEventDTO;
import com.collab.trello_backend.model.TaskCard;
import com.collab.trello_backend.service.BoardService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {

    private final BoardService boardService;

    public WebSocketController(BoardService boardService) {
        this.boardService = boardService;
    }

    @MessageMapping("/move-card")
    @SendTo("/topic/board-updates")
    public BoardEventDTO handleCardMove(BoardEventDTO event) {
        boardService.moveCard(event.getCardId(), event.getTargetColumnId(), event.getNewPosition());
        event.setAction("MOVE");
        return event;
    }

    @MessageMapping("/create-card")
    @SendTo("/topic/board-updates")
    public BoardEventDTO handleCardCreate(BoardEventDTO event) {
        TaskCard newCard = boardService.createCardInColumn(
            event.getTargetColumnId(), 
            event.getTitle(), 
            event.getNewPosition()
        );
        
        BoardEventDTO responseEvent = new BoardEventDTO();
        responseEvent.setAction("CREATE");
        responseEvent.setCardId(newCard.getId());
        responseEvent.setTitle(newCard.getTitle());
        responseEvent.setDescription(newCard.getDescription());
        responseEvent.setTargetColumnId(event.getTargetColumnId());
        responseEvent.setNewPosition(event.getNewPosition());
        
        return responseEvent;
    }

    @MessageMapping("/update-card-description")
    @SendTo("/topic/board-updates")
    public BoardEventDTO handleDescriptionUpdate(BoardEventDTO event) {
        // Delegate to boardService instead of calling an undeclared repository
        boardService.updateCardDescription(event.getCardId(), event.getDescription());
        
        event.setAction("UPDATE_DESC");
        return event;
    }
}