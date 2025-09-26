module co.edu.uniquindio.proyectofinalcode {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.proyectofinalcode to javafx.fxml;
    exports co.edu.uniquindio.proyectofinalcode;
}