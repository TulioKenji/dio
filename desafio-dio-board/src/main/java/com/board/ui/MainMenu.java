package com.board.ui;

import com.board.persistence.Entity.BoardEntity;
import com.board.persistence.dao.BoardDao;
import com.board.service.BoardService;
import lombok.RequiredArgsConstructor;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import static com.board.persistence.config.ConnectionConfig.getConnection;

@RequiredArgsConstructor
public class MainMenu {
    Scanner scanner = new Scanner(System.in);




    public void execute() throws SQLException {
        System.out.println("Bem vindo ao gerenciador de boards, escolha a opção desejada");
        int option = -1;
        while (true){
            System.out.println("1 - Criar um novo board");
            System.out.println("2 - Selecionar um board existente");
            System.out.println("3 - Excluir um board");
            System.out.println("4 - Sair");
            option = scanner.nextInt();
            switch (option){
                case 1 -> createBoard();
                case 2 -> selectBoard();
                case 3 -> deleteBoard();
                case 4 -> System.exit(0);
                default -> System.out.println("Opção inválida, informe uma opção do menu");
            }
        }
    }

    public void createBoard(){
        System.out.println("Digite o nome do board");
        String name = scanner.next();
        BoardEntity board = new BoardEntity();
        board.setName(name);
        try(var connection = getConnection()){
            BoardDao boardDao = new BoardDao(connection);
            boardDao.insert(board);
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void selectBoard() throws SQLException {
        try(var connection = getConnection()){
            BoardService boardService = new BoardService(connection);
            boardService.findAll();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        System.out.println("selecione o id do board");
        long id = scanner.nextLong();
        new BoardMenu(id).execute();
    }

    public void deleteBoard(){
        System.out.println("Digite o id do board");
        long id = scanner.nextLong();
        try(var connection = getConnection()){
            BoardDao boardDao = new BoardDao(connection);
            boardDao.delete(id);
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

}
