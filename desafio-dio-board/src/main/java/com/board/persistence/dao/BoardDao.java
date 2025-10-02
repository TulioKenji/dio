package com.board.persistence.dao;

import com.board.persistence.Entity.BoardEntity;
import lombok.AllArgsConstructor;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class BoardDao {
    private Connection connection;

    public BoardEntity insert(final BoardEntity content){
        String sql = "INSERT INTO `board` (name) values(?);";

        try(var statement = connection.prepareStatement(sql)){
            statement.setString(1, content.getName());
            statement.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return content;
    }

    public void delete(final Long id){
        String sql = "DELETE FROM `board` where id = ?;";
        try(var statement = connection.prepareStatement(sql)){
            statement.setLong(1, id);
            statement.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public Optional<BoardEntity> findByID(final Long id){
        String sql = "SELECT * FROM `board` where id = ?;";
        try(var statement = connection.prepareStatement(sql)){
            statement.setLong(1, id);
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            if (resultSet.next()){
                var entity = new BoardEntity();
                entity.setId(resultSet.getLong("id"));
                entity.setName(resultSet.getString("name"));
                return Optional.of(entity);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return Optional.empty();
    }

    public List<BoardEntity> findAll(){
        String sql = "SELECT * FROM `board`;";
        List<BoardEntity> boards = new ArrayList<>();
        try(var statement = connection.prepareStatement(sql)){
            statement.executeQuery();
            var resultSet = statement.getResultSet();

            while (resultSet.next()) {
                var entity = new BoardEntity();
                entity.setId(resultSet.getLong("id"));
                entity.setName(resultSet.getString("name"));
                boards.add(entity);
            }
            }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return boards;
    }
}
