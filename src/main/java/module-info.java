module ru.re0one.lab3 {
    requires javafx.controls;
    requires javafx.fxml;


    opens ru.re0one.lab3 to javafx.fxml;
    exports ru.re0one.lab3;
}