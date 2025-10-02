package com.board.persistence.Entity;

import lombok.Data;

import java.util.ArrayList;

@Data
public class BoardEntity {
    private Long id;
    private String name;
    private ArrayList<ColumnEntity> columns;
}
