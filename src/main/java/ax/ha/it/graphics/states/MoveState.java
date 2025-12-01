package ax.ha.it.graphics.states;

import ax.ha.it.graphics.commands.Command;
import ax.ha.it.graphics.DrawingPane;
import ax.ha.it.graphics.commands.MoveShapeCommand;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;

public class MoveState implements DrawingState {

    private Node selectedShape;
    private double offsetX, offsetY;
    private double originalX, originalY;
    private boolean isDragging = false;

    @Override
    public void handleMousePressed(MouseEvent event, DrawingPane pane) {
        if (event.isPrimaryButtonDown()) {
            
            for (int i = pane.getChildren().size() - 1; i >= 0; i--) {
                Node node = pane.getChildren().get(i);
                if (node.contains(event.getX(), event.getY())) {
                    selectedShape = node;
                    isDragging = true;

                    
                    originalX = node.getLayoutX();
                    originalY = node.getLayoutY();

                    
                    offsetX = event.getX() - node.getLayoutX();
                    offsetY = event.getY() - node.getLayoutY();

                    break;
                }
            }
        } else if (event.isSecondaryButtonDown()) {
            
            for (int i = pane.getChildren().size() - 1; i >= 0; i--) {
                Node node = pane.getChildren().get(i);
                if (node.contains(event.getX(), event.getY())) {
                    pane.removeShapeWithCommand(node);
                    break;
                }
            }
        }
    }

    @Override
    public void handleMouseMoved(MouseEvent event, DrawingPane pane) {}

    @Override
    public void handleMouseDragged(MouseEvent event, DrawingPane pane) {
        if (isDragging && selectedShape != null) {
            
            selectedShape.setLayoutX(event.getX() - offsetX);
            selectedShape.setLayoutY(event.getY() - offsetY);
        }
    }

    @Override
    public void handleMouseReleased(MouseEvent event, DrawingPane pane) {
        if (isDragging && selectedShape != null) {
            
            double finalX = selectedShape.getLayoutX();
            double finalY = selectedShape.getLayoutY();

            if (originalX != finalX || originalY != finalY) {
                Command moveCommand = new MoveShapeCommand(selectedShape, originalX, originalY, finalX, finalY);
                pane.executeCommand(moveCommand);
            }

            selectedShape = null;
            isDragging = false;
        }
    }

    @Override
    public void handleMouseClicked(MouseEvent event, DrawingPane pane) {}
}