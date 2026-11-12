module br.eti.norio.dukemarket.javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    
    requires java.sql;

    opens br.eti.norio.dukemarket.javafx to javafx.fxml;
    opens br.eti.norio.dukemarket.javafx.controller to javafx.fxml;
    
    exports br.eti.norio.dukemarket.javafx;
    exports br.eti.norio.dukemarket.javafx.controller;
    exports br.eti.norio.dukemarket.javafx.DAO;
    exports br.eti.norio.dukemarket.javafx.model;
    exports connection;
    
    requires mysql.connector.java;
    
}
