module br.com.habittracker {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens br.com.habittracker.controller to javafx.fxml;

    exports br.com.habittracker;
}