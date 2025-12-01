module ax.ha.it.graphics {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens ax.ha.it.graphics to javafx.fxml;
    exports ax.ha.it.graphics;
    exports ax.ha.it.graphics.commands;
    opens ax.ha.it.graphics.commands to javafx.fxml;
    exports ax.ha.it.graphics.states;
    opens ax.ha.it.graphics.states to javafx.fxml;
}