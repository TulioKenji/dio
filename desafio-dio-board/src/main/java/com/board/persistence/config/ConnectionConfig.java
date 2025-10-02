package com.board.persistence.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionConfig {

    public static Connection getConnection() throws SQLException {
        var connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/desafioboard","springuser", "");
        return connection;
    }

}

//  ./gradlew flywayMigrate
// no banco CREATE USER 'jbdcuser'@'localhost' IDENTIFIED BY '';
//          GRANT ALL PRIVILEGES ON desafiodiogof.* TO 'jbdcuser'@'localhost';