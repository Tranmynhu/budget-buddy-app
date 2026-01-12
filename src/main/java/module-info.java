module org.example.budgetbuddy {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.postgresql.jdbc;


    opens org.example.budgetbuddy to javafx.fxml;
    exports org.example.budgetbuddy;
}