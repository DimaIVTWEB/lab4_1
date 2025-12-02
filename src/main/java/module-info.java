module io.jfxdevelop.lab4_1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens io.jfxdevelop.lab4_1 to javafx.fxml;
    exports io.jfxdevelop.lab4_1;
}