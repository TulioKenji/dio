package com.board.ui;

import com.board.persistence.Entity.CardEntity;
import com.board.persistence.dao.CardDao;
import lombok.RequiredArgsConstructor;

import static com.board.persistence.config.ConnectionConfig.getConnection;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

@RequiredArgsConstructor
public class ColumnMenu {

    private final long id;
    Scanner scanner = new Scanner(System.in);

    public void execute() throws SQLException {
        showCards();
        System.out.println("Bem vindo ao gerenciador da coluna, escolha a opção desejada");
        int option = -1;
        while (true){
            System.out.println("1 - Criar um novo card");
            System.out.println("2 - Selecionar um card existente");
            System.out.println("3 - Excluir um card");
            System.out.println("4 - Sair");
            option = scanner.nextInt();
            switch (option){
                case 1 -> createCard();
                case 2 -> selectCard();
                case 3 -> deleteCard();
                case 4 -> new MainMenu().execute();
                default -> System.out.println("Opção inválida, informe uma opção do menu");
            }
        }
    }

    public void showCards() throws SQLException{
        CardDao cardDao = new CardDao(getConnection());
        List<CardEntity> cards = cardDao.findByColumn(id);
        for(CardEntity c:cards){
            System.out.println(c);
        }
    }

    public void createCard() throws SQLException{
        System.out.println("Digite o titulo do card");
        String title = scanner.next();
        System.out.println("Digite a descricao do card");
        String description = scanner.next();

        CardEntity card = new CardEntity();
        card.setTitle(title);
        card.setDescription(description);
        card.setIdColumn(id);

        CardDao cardDao = new CardDao(getConnection());
        cardDao.insert(card);
        System.out.println("Card criado com sucesso");
    }

    public void selectCard() throws SQLException{
        System.out.println("Digite o id do card");
        long idCard = scanner.nextLong();
        new CardMenu(idCard).execute();
    }

    public void deleteCard() throws SQLException{
        System.out.println("Digite o id do card");
        long idCard = scanner.nextLong();

        CardDao cardDao = new CardDao(getConnection());
        cardDao.delete(idCard);
        System.out.println("Card deletado com sucesso");
    }
}
