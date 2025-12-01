package ax.ha.it.graphics.commands;

import ax.ha.it.graphics.commands.Command;
import javafx.scene.Node;

public class MoveShapeCommand implements Command {

    private final Node shape;
    private final double oldX, oldY;
    private final double newX, newY;

    public MoveShapeCommand(Node shape, double oldX, double oldY, double newX, double newY) {
        this.shape = shape;
        this.oldX = oldX;
        this.oldY = oldY;
        this.newX = newX;
        this.newY = newY;
    }

    @Override
    public void execute() {
        shape.setLayoutX(newX);
        shape.setLayoutY(newY);
    }

    @Override
    public void undo() {
        shape.setLayoutX(oldX);
        shape.setLayoutY(oldY);
    }
}