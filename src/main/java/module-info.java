module com.app {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;

    requires jakarta.persistence;
    requires org.hibernate.orm.core;
    requires javafx.base;
    requires lombok;
    requires jakarta.validation;
    requires java.desktop;

    opens com.app to javafx.fxml, org.hibernate.orm.core;
    opens com.app.model to org.hibernate.orm.core, lombok, jakarta.validation;
    opens com.app.controller to javafx.fxml, lombok, java.desktop, javafx.base;
    opens com.app.controller.dialogs to javafx.fxml, lombok, java.desktop, javafx.base;
    opens com.app.persistencia to org.hibernate.orm.core, jakarta.persistence;

    exports com.app;
    exports com.app.model;
    exports com.app.controller;
    exports com.app.controller.dialogs;
    exports com.app.logic;
    exports com.app.persistencia;
}
