module org.example.crud_videojuegos {
    requires javafx.controls;
    requires javafx.fxml;

    // Add javafx.graphics here separated by a comma
    opens org.example.crud_videojuegos.main to  javafx.graphics;
    opens org.example.crud_videojuegos to javafx.fxml;

    exports org.example.crud_videojuegos.main;
}