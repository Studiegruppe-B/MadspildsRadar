module org.example.madspildsradar {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    opens org.example.madspildsradar to javafx.fxml;
    opens util to org.junit.platform.commons;
    exports org.example.madspildsradar;
}
