module com.example.salva_jbdc {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.salva_jbdc to javafx.fxml;
    exports com.example.salva_jbdc;
}
