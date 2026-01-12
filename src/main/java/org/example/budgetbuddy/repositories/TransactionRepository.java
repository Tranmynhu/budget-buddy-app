package org.example.budgetbuddy.repositories;

import org.example.budgetbuddy.configs.DatasourceConfig;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class TransactionRepository {
    public static void main(String[] args) {
        TransactionRepository transactionRepository = new TransactionRepository();
        transactionRepository.createTransaction("Grocery Shopping", 150.75);
    }
    public void createTransaction(String description, double amount) {
        try {
            Connection connection = DatasourceConfig.getConnection();
            String sql = "INSERT INTO transaction (date, description, amount) VALUES (?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setObject(1, LocalDateTime.now());
            preparedStatement.setString(2, description);
            preparedStatement.setDouble(3, amount);

            preparedStatement.execute();
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
