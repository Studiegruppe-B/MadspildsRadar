module org.example.madspildsradar {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.gluonhq.charm.glisten;
    requires com.gluonhq.attach.util;
    requires com.gluonhq.attach.display;
    requires com.gluonhq.attach.lifecycle;
    requires com.gluonhq.attach.statusbar;
    requires com.gluonhq.attach.storage;
    requires com.gluonhq.attach.device;
    requires org.controlsfx.controls;
    requires java.sql;
    requires org.xerial.sqlitejdbc;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;

    opens org.example.madspildsradar to javafx.fxml;
    opens util to org.junit.platform.commons;
    opens main to org.junit.platform.commons;
    exports org.example.madspildsradar;
}
