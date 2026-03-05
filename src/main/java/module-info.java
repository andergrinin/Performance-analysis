module com.example.newasdprog {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.newasdprog to javafx.fxml;
    exports com.example.newasdprog;
}