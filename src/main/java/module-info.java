module org.example.madspildsradar {
    requires javafx.controls;
    requires javafx.fxml;

    opens org.example.madspildsradar to javafx.fxml;
    exports org.example.madspildsradar;
}
