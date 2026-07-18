module org.example.crud_videojuegos {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.crud_videojuegos to javafx.fxml;
    exports org.example.crud_videojuegos;
}