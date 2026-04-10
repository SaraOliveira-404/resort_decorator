module senai.decoretor {
    requires javafx.controls;
    requires javafx.fxml;


    opens senai.decorator to javafx.fxml;
    exports senai.decorator;
}