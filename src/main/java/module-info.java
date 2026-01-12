module org.example.budgetbuddy {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.budgetbuddy to javafx.fxml;
    exports org.example.budgetbuddy;
}