module org.myproject.aplikasitiketbioskop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.myproject.aplikasitiketbioskop to javafx.fxml;
    exports org.myproject.aplikasitiketbioskop;
    exports org.myproject.aplikasitiketbioskop.controller;
    opens org.myproject.aplikasitiketbioskop.controller to javafx.fxml;
}