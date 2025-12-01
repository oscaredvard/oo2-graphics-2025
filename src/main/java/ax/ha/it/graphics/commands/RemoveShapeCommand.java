package ax.ha.it.graphics.commands;

import ax.ha.it.graphics.commands.Command;
import ax.ha.it.graphics.DrawingPane;
import javafx.scene.Node;

public class RemoveShapeCommand implements Command {

    private final DrawingPane pane;
    private final Node shape;
    private final int index;

    public RemoveShapeCommand(DrawingPane pane, Node shape) {
        this.pane = pane;
        this.shape = shape;
        this.index = pane.getChildren().indexOf(shape);
    }

    @Override
    public void execute() {
        pane.getChildren().remove(shape);
    }

    @Override
    public void undo() {
        
        if (index >= 0 && index <= pane.getChildren().size()) {
            pane.getChildren().add(index, shape);
        } else {
            pane.getChildren().add(shape);
        }
    }
}
