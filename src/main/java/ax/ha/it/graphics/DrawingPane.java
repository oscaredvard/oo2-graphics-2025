package ax.ha.it.graphics;

import ax.ha.it.graphics.commands.AddShapeCommand;
import ax.ha.it.graphics.commands.Command;
import ax.ha.it.graphics.commands.CommandManager;
import ax.ha.it.graphics.commands.RemoveShapeCommand;
import ax.ha.it.graphics.states.DrawingState;
import javafx.scene.Node;
import javafx.scene.layout.*;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

/**
 * View part of the MVC architecture.
 * Create Shapes and add them to this Pane
 *
 * @author joakim
 */
public class DrawingPane extends Pane {

    private DrawingState drawingState;
    private final CommandManager commandManager = new CommandManager();

    /**
     * Constructor
     */
    public DrawingPane() {

        setOnMousePressed(mouseEvent -> {
            if (drawingState != null) {
                drawingState.handleMousePressed(mouseEvent, this);
            }
        });

        setOnMouseReleased(mouseEvent -> {
            if (drawingState != null) {
                drawingState.handleMouseReleased(mouseEvent, this);
            }
        });

        setOnMouseMoved(mouseEvent -> {
            if (drawingState != null) {
                drawingState.handleMouseMoved(mouseEvent, this);
            }
        });

        setOnMouseDragged(mouseEvent -> {
            if (drawingState != null) {
                drawingState.handleMouseDragged(mouseEvent, this);
            }
        });

        setOnMouseClicked(mouseEvent -> {
            if (drawingState != null) {
                drawingState.handleMouseClicked(mouseEvent, this);
            }
        });

        setBorder(new Border(new BorderStroke(Paint.valueOf("BLACK"),
                BorderStrokeStyle.SOLID,
                CornerRadii.EMPTY,
                BorderWidths.DEFAULT)));


        final Rectangle outputClip = new Rectangle();
        setClip(outputClip);
        layoutBoundsProperty().addListener((ov, oldValue, newValue) -> {
            outputClip.setWidth(newValue.getWidth());
            outputClip.setHeight(newValue.getHeight());
        });
    }

    void setDrawingState(DrawingState state) {
        this.drawingState = state;
    }

    public void addShapeWithCommand(Node shape) {
        Command command = new AddShapeCommand(this, shape);
        commandManager.executeCommand(command);
    }

    public void removeShapeWithCommand(Node shape) {
        Command command = new RemoveShapeCommand(this, shape);
        commandManager.executeCommand(command);
    }

    public void executeCommand(Command command) {
        commandManager.executeCommand(command);
    }

    public void undo() {
        commandManager.undo();
    }

    public void redo() {
        commandManager.redo();
    }

    public void clear() {
        getChildren().clear();
        commandManager.clear();
    }
}