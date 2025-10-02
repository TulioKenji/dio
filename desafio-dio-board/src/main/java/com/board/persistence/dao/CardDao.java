package com.board.persistence.dao;

import com.board.persistence.Entity.CardEntity;
import com.board.persistence.Entity.ColumnEntity;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class CardDao {
    private Connection connection;

    public CardEntity insert(final CardEntity content){
        String sql = "INSERT INTO `card` (title, description, id_column) values(?, ?, ?);";

        try(var statement = connection.prepareStatement(sql)){
            statement.setString(1, content.getTitle());
            statement.setString(2, content.getDescription());
            statement.setLong(3, content.getIdColumn());
            statement.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return content;
    }

    public CardEntity updateBlock(final CardEntity content){
        String sql = "UPDATE `card` SET blocked = ?, motive = ? where id =?;";

        try(var statement = connection.prepareStatement(sql)){
            statement.setBoolean(1, content.isBlocked());
            statement.setString(2, content.getMotive());
            statement.setLong(3, content.getId());
            statement.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return content;
    }

    public void updateColumn(final CardEntity content){
        String sql = "UPDATE `card` SET id_column = ? where id =?;";

        try(var statement = connection.prepareStatement(sql)){
            statement.setLong(1, content.getIdColumn());
            statement.setLong(2, content.getId());
            statement.executeUpdate();
            System.out.println("Mudado com sucesso");
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void delete(final long id){
        String sql = "DELETE FROM `card` where id = ?;";
        try(var statement = connection.prepareStatement(sql)){
            statement.setLong(1, id);
            statement.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public Optional<CardEntity> findByID(long id){
        String sql = "SELECT * FROM `card` where id = ?;";
        try(var statement = connection.prepareStatement(sql)){
            statement.setLong(1, id);
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            if (resultSet.next()){
                var entity = new CardEntity();
                entity.setId(resultSet.getLong("id"));
                entity.setTitle(resultSet.getString("title"));
                entity.setDescription(resultSet.getString("description"));
                entity.setIdColumn(resultSet.getLong("id_column"));
                entity.setBlocked(resultSet.getBoolean("blocked"));
                entity.setMotive(resultSet.getString("motive"));
                return Optional.of(entity);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return Optional.empty();
    }

    public List<CardEntity> findByColumn(long idColumn){
        String sql = "SELECT * FROM `card` where id_column = ?;";
        List<CardEntity> cards = new ArrayList<>();
        try(var statement = connection.prepareStatement(sql)){
            statement.setLong(1, idColumn);
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            while (resultSet.next()){
                var entity = new CardEntity();
                entity.setId(resultSet.getLong("id"));
                entity.setTitle(resultSet.getString("title"));
                entity.setDescription(resultSet.getString("description"));
                entity.setIdColumn(resultSet.getLong("id_column"));
                entity.setBlocked(resultSet.getBoolean("blocked"));
                entity.setMotive(resultSet.getString("motive"));
                cards.add(entity);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }

        return cards;
    }

}
