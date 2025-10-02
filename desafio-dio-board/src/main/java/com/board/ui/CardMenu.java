package com.board.ui;

import com.board.persistence.Entity.CardEntity;
import com.board.persistence.dao.CardDao;
import com.board.service.CardService;
import com.board.service.ColumnService;
import lombok.RequiredArgsConstructor;

import java.sql.SQLException;
import java.util.Optional;
import java.util.Scanner;
import static com.board.persistence.config.ConnectionConfig.getConnection;

@RequiredArgsConstructor
public class CardMenu {
    private final long id;

    Scanner scanner = new Scanner(System.in);

    public void execute() throws SQLException{
        System.out.println("Bem vindo ao gerenciador do card, escolha a opção desejada");

        int option = -1;
        while (true){
            System.out.println("1 - Avançar o card");
            System.out.println("2 - Cancelar o card");
            System.out.println("3 - Bloquear/desbloquear o card");
            System.out.println("4 - Sair");
            option = scanner.nextInt();
            switch (option){
                case 1 -> changeCard();
                case 2 -> cancelCard();
                case 3 -> blockCard();
                case 4 -> new MainMenu().execute();
                default -> System.out.println("Opção inválida, informe uma opção do menu");
            }
        }
    }

    public void changeCard() throws SQLException{
        ColumnService columnService = new ColumnService();
        columnService.changeCard(id);
    }

    public void cancelCard() throws SQLException{
        ColumnService columnService = new ColumnService();
        columnService.cancelCard(id);
    }

    public void blockCard() throws SQLException{
        System.out.println("Digite o motivo");
        String motivo = scanner.next();
        CardDao cardDao = new CardDao(getConnection());
        Optional<CardEntity> card = cardDao.findByID(id);
        boolean block = card.get().isBlocked();

        CardService cardService = new CardService(getConnection());
        cardService.updateBlock(id,block,motivo);
    }
}
