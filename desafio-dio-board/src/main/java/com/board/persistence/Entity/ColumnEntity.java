package com.board.persistence.Entity;

import lombok.Data;

import java.util.ArrayList;

@Data
public class ColumnEntity {
    private Long id;
    private String name;
    private String type;
    private Long idBoard;
    private ArrayList<CardEntity> cards;
}
