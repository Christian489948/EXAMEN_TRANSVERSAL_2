module cl.duoc.motorsur.tallermecanicomotorsur {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;


    exports cl.duoc.motorsur.tallermecanicomotorsur to javafx.graphics;
    opens cl.duoc.motorsur.tallermecanicomotorsur.controller to javafx.fxml;
    exports cl.duoc.motorsur.tallermecanicomotorsur.controller to javafx.graphics;
}