module org.example.madspildsradar {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires org.json;


    opens org.example.madspildsradar to javafx.fxml;
    exports org.example.madspildsradar;
}