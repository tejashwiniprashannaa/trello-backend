package com.collab.trello_backend.model;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "task_cards")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class TaskCard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(name = "position_order")
    private int positionOrder;

    @ManyToOne
    @JoinColumn(name = "column_id", nullable = false)
    @JsonIgnore
    private TaskColumn column;
}