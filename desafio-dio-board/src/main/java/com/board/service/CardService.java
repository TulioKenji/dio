package com.board.service;

import com.board.persistence.Entity.CardEntity;
import com.board.persistence.dao.CardDao;
import lombok.AllArgsConstructor;

import java.sql.Connection;

@AllArgsConstructor
public class CardService {
    private Connection connection;

    public void updateBlock(Long id, boolean block, String motive){
        if(motive.isEmpty() || motive.isBlank()){
            System.out.println("Falta o motivo");
            return;
        }
        var card = new CardEntity();
        card.setId(id);
        card.setBlocked(block);
        card.setMotive(motive);

        CardDao cardDao = new CardDao(connection);
        cardDao.updateBlock(card);
        if(block){
            System.out.println("Bloqueado!");
            return;
        }
        System.out.println("Desbloqueado!");
    }


}
