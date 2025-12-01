package ax.ha.it.graphics.commands;

import ax.ha.it.graphics.DrawingPane;
import javafx.scene.Node;

public class AddShapeCommand implements Command {

    private final DrawingPane pane;
    private final Node shape;

    public AddShapeCommand(DrawingPane pane, Node shape) {
        this.pane = pane;
        this.shape = shape;
    }

    @Override
    public void execute() {
        pane.getChildren().add(shape);
    }

    @Override
    public void undo() {
        pane.getChildren().remove(shape);
    }
}