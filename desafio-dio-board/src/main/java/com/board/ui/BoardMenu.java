package com.board.ui;


import com.board.persistence.Entity.ColumnEntity;
import com.board.persistence.dao.BoardDao;
import com.board.persistence.dao.ColumnDao;
import com.board.service.BoardService;
import lombok.RequiredArgsConstructor;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import static com.board.persistence.config.ConnectionConfig.getConnection;

@RequiredArgsConstructor
public class BoardMenu {
    private final long id;
    Scanner scanner = new Scanner(System.in);

    public void execute() throws SQLException {
        System.out.println("Bem vindo ao gerenciador do board, escolha a opção desejada");
        showColumns();
        int option = -1;
        while (true){
            System.out.println("1 - Criar uma coluna");
            System.out.println("2 - Selecionar uma coluna");
            System.out.println("3 - Excluir uma coluna");
            System.out.println("4 - mudar o tipo de uma coluna");
            System.out.println("5 - Sair");
            option = scanner.nextInt();
            switch (option){
                case 1 -> createColumn();
                case 2 -> selectColumn();
                case 3 -> deleteColumn();
                case 4 -> changeColumn();
                case 5 -> new MainMenu().execute();
                default -> System.out.println("Opção inválida, informe uma opção do menu");
            }
        }
    }

    public void showColumns() throws SQLException {
        ColumnDao columnDao = new ColumnDao(getConnection());
        List<ColumnEntity> columns = columnDao.findByBoard(id);

        for(ColumnEntity c:columns){
            System.out.println(c);
        }
    }

    public void createColumn() throws SQLException {
        System.out.println("Digite o nome da coluna");
        String name = scanner.next();
        ColumnDao columnDao = new ColumnDao(getConnection());
        ColumnEntity column = new ColumnEntity();
        column.setName(name);
        column.setIdBoard(id);
        columnDao.insert(column);
        System.out.println("Criado com sucesso");
    }

    public void selectColumn() throws SQLException{
        System.out.println("Digite o id da coluna");
        long idColumn = scanner.nextLong();
        new ColumnMenu(idColumn).execute();
    }

    public void deleteColumn() throws SQLException{
        System.out.println("Digite o id da coluna");
        long idColumn = scanner.nextLong();

        BoardDao boardDao = new BoardDao(getConnection());
        boardDao.delete(idColumn);
        System.out.println("deletado");
    }

    public void changeColumn() throws SQLException{
        System.out.println("Digite o id da coluna");
        long idColumn = scanner.nextLong();
        System.out.println("Digite o tipo");
        String type = scanner.next();
        BoardService boardService = new BoardService(getConnection());
        boardService.changeCollumn(id,idColumn, type);
    }
}
