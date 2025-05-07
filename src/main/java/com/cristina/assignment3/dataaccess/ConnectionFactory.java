package com.cristina.assignment3.dataaccess;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.logging.Logger;

public class ConnectionFactory {
    private static final Logger LOGGER = Logger.getLogger(ConnectionFactory.class.getName());
    private static final String DRIVER = "org.postgresql.Driver";
    private static final String DBURL = "jdbc:postgresql://localhost:5432/PT_Assignment3";
    private static final String USER = "postgres";
    private static final String PASSWORD = "cris1706";

    private static ConnectionFactory singleInstance = new ConnectionFactory();

    private ConnectionFactory() {
        try{
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private Connection createConnection(){

    }

    public static Connection getConnection(){

    }

    public static void close(Connection connection){

    }

    public static void close(Statement statement){

    }

    public static void close(ResultSet resultSet){

    }
}
