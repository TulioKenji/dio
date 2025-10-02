package com.board.service;

import com.board.persistence.Entity.CardEntity;
import com.board.persistence.Entity.ColumnEntity;
import com.board.persistence.dao.BoardDao;
import com.board.persistence.dao.CardDao;
import com.board.persistence.dao.ColumnDao;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public class ColumnService {
    Connection connection;
    public void changeCard(long idCard){
        CardDao cardDao = new CardDao(connection);
        Optional<CardEntity> card = cardDao.findByID(idCard);

        if(card.isEmpty()){
            System.out.println("Card não encontrado");
            return;
        }
        ColumnDao columnDao = new ColumnDao(connection);
        Optional<ColumnEntity> column = columnDao.findByID(card.get().getIdColumn());
        List<ColumnEntity> columnEntities = columnDao.findByBoard(column.get().getIdBoard());

        String type = column.get().getType();
        CardEntity newcard = new CardEntity();
        newcard.setId(card.get().getId());

        if(type.equals("p")){
            for(ColumnEntity c: columnEntities){
                if(c.getType().equals("i")){
                    newcard.setIdColumn(c.getId());
                    cardDao.updateColumn(newcard);
                    System.out.println("Card atualizado com sucesso");
                    return;
                }
            }
        }
        if(type.equals("i")){
            for(ColumnEntity c: columnEntities){
                if(c.getType().equals("f")){
                    newcard.setIdColumn(c.getId());
                    cardDao.updateColumn(newcard);
                    System.out.println("Card atualizado com sucesso");
                    return;
                }
            }
        }
        System.out.println("Crie a coluna desejada primeiro");
    }

    public void cancelCard(long idCard){
        CardDao cardDao = new CardDao(connection);
        Optional<CardEntity> card = cardDao.findByID(idCard);

        if(card.isEmpty()){
            System.out.println("Card não encontrado");
            return;
        }
        ColumnDao columnDao = new ColumnDao(connection);
        Optional<ColumnEntity> column = columnDao.findByID(card.get().getIdColumn());
        List<ColumnEntity> columnEntities = columnDao.findByBoard(column.get().getIdBoard());

        String type = column.get().getType();
        CardEntity newcard = new CardEntity();
        newcard.setId(card.get().getId());
        if(type.equals("f")){
            System.out.println("Negado, card finalizado");
            return;
        }

            for(ColumnEntity c: columnEntities){
                if(c.getType().equals("c")){
                    newcard.setIdColumn(c.getId());
                    cardDao.updateColumn(newcard);
                    System.out.println("Cancelado");
                    return;
                }
            }

        System.out.println("Crie a coluna cancelada primeiro");
    }
}
