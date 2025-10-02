package com.board.persistence.Entity;

import lombok.Data;

@Data
public class CardEntity {
    private Long id;
    private String title;
    private String description;
    private boolean blocked;
    private String motive;
    private Long idColumn;
}
