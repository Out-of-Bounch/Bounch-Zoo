module zoo.bounchzoo {
    requires javafx.controls;
    requires javafx.fxml;


    opens zoo.bounchzoo to javafx.fxml;
    exports zoo.bounchzoo;
}