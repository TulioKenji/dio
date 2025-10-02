package com.board.persistence.dao;


import com.board.persistence.Entity.ColumnEntity;
import lombok.AllArgsConstructor;


import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class ColumnDao {
    private Connection connection;

    public ColumnEntity insert(ColumnEntity content){
        String sql = "INSERT INTO `column` (name, id_board) values(?,?)";
        try(var statement = connection.prepareStatement(sql)){
            statement.setString(1, content.getName());
            statement.setLong(2,content.getIdBoard());
            statement.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return content;
    }

    public void delete(final Long id){
        String sql = "DELETE FROM `column` where id = ?;";
        try(var statement = connection.prepareStatement(sql)){
            statement.setLong(1, id);
            statement.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public ColumnEntity updateType(ColumnEntity content){
        String sql = "UPDATE `column` SET type = ? where id = ?";
        try(var statement = connection.prepareStatement(sql)){
            statement.setString(1, String.valueOf(content.getType()));
            statement.setLong(2,content.getId());
            statement.executeUpdate();
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return content;
    }

    public Optional<ColumnEntity> findByID(final Long id){
        String sql = "SELECT * FROM `column` where id = ?;";
        try(var statement = connection.prepareStatement(sql)){
            statement.setLong(1, id);
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            if (resultSet.next()){
                var entity = new ColumnEntity();
                entity.setId(resultSet.getLong("id"));
                entity.setName(resultSet.getString("name"));
                entity.setType(resultSet.getString("type"));
                entity.setIdBoard(resultSet.getLong("id_board"));
                return Optional.of(entity);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return Optional.empty();
    }

    public List<ColumnEntity> findByBoard(final Long id){
        String sql = "SELECT * FROM `column` where id_board = ?;";
        List<ColumnEntity> columns = new ArrayList<>();
        try(var statement = connection.prepareStatement(sql)){
            statement.setLong(1, id);
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            while (resultSet.next()){
                var entity = new ColumnEntity();
                entity.setId(resultSet.getLong("id"));
                entity.setName(resultSet.getString("name"));
                entity.setType(resultSet.getString("type"));
                entity.setIdBoard(resultSet.getLong("id_board"));
                columns.add(entity);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return columns;
    }

}
