package com.board.service;

import com.board.persistence.Entity.BoardEntity;
import com.board.persistence.Entity.ColumnEntity;
import com.board.persistence.dao.BoardDao;
import com.board.persistence.dao.ColumnDao;
import lombok.AllArgsConstructor;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class BoardService {

    private final Connection connection;

    public void findAll(){
        var dao = new BoardDao(connection);
        List<BoardEntity> boards = dao.findAll();
        for(BoardEntity b:boards){
            System.out.println("id: "+b.getId()+" name: "+b.getName());
        }
    }
    public void findColumn(long id){
        var dao = new ColumnDao(connection);
        List<ColumnEntity> columns = dao.findByBoard(id);
        if(columns.isEmpty()){
            System.out.println("Board vazio");
            return;
        }
        System.out.println("Colunas board "+id);
        for(ColumnEntity c: columns) {
            System.out.println(c);
        }
    }

    public void changeCollumn(long id, long idColumn, String type){
        var dao = new ColumnDao(connection);
        Optional<ColumnEntity> column = dao.findByID(idColumn);
        if(column.isEmpty()){
            System.out.println("Coluna nao encontrada");
            return;
        }
        List<ColumnEntity> columns = dao.findByBoard(id);
        if(type.equals("i") || type.equals("c") || type.equals("f")) {
            for (ColumnEntity c : columns) {
                if(c.getType().equals(type)){
                    System.out.println("Negado");
                    return;
                }
            }
        }
        var entity = new ColumnEntity();
        entity.setId(idColumn);
        entity.setType(type);
        dao.updateType(entity);
        System.out.println("Sucesso");
    }
}
