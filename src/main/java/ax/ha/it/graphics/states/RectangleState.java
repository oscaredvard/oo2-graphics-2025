package ax.ha.it.graphics.states;

import ax.ha.it.graphics.commands.Command;
import ax.ha.it.graphics.DrawingPane;
import ax.ha.it.graphics.commands.MoveShapeCommand;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

public class RectangleState implements DrawingState {

    private Rectangle currentRectangle;
    private double startX, startY;
    private boolean drawingRectangle = false;

    private Node selectedShape;
    private double dragStartX, dragStartY;
    private double originalLayoutX, originalLayoutY;
    private boolean isDragging = false;
    private boolean wasDragged = false;

    @Override
    public void handleMousePressed(MouseEvent event, DrawingPane pane) {
        wasDragged = false;

        if (event.isPrimaryButtonDown()) {
            if (!drawingRectangle) {
                
                drawingRectangle = true;
                startX = event.getX();
                startY = event.getY();

                currentRectangle = new Rectangle();
                currentRectangle.setFill(Paint.valueOf("WHITE"));
                currentRectangle.setStroke(Paint.valueOf("BLACK"));
                currentRectangle.setX(startX);
                currentRectangle.setY(startY);

                pane.getChildren().add(currentRectangle);
            } else {
                
                drawingRectangle = false;

                Rectangle completedRectangle = currentRectangle;
                currentRectangle = null;

                pane.getChildren().remove(completedRectangle);
                pane.addShapeWithCommand(completedRectangle);
            }
        } else if (event.isSecondaryButtonDown()) {
            if (currentRectangle != null) {
                
                drawingRectangle = false;
                pane.getChildren().remove(currentRectangle);
                currentRectangle = null;
            } else {
                
                for (int i = pane.getChildren().size() - 1; i >= 0; i--) {
                    Node node = pane.getChildren().get(i);

                    
                    if (node.getBoundsInParent().contains(event.getX(), event.getY())) {
                        
                        selectedShape = node;
                        isDragging = true;

                        
                        dragStartX = event.getX();
                        dragStartY = event.getY();

                        
                        originalLayoutX = node.getLayoutX();
                        originalLayoutY = node.getLayoutY();

                        break;
                    }
                }
            }
        }
    }

    @Override
    public void handleMouseMoved(MouseEvent event, DrawingPane pane) {
        if (drawingRectangle && currentRectangle != null) {
            double x = event.getX();
            double y = event.getY();

            currentRectangle.setX(Math.min(startX, x));
            currentRectangle.setY(Math.min(startY, y));
            currentRectangle.setWidth(Math.abs(x - startX));
            currentRectangle.setHeight(Math.abs(y - startY));
        }
    }

    @Override
    public void handleMouseDragged(MouseEvent event, DrawingPane pane) {
        if (isDragging && selectedShape != null) {
            wasDragged = true;

            
            double deltaX = event.getX() - dragStartX;
            double deltaY = event.getY() - dragStartY;

            
            selectedShape.setLayoutX(originalLayoutX + deltaX);
            selectedShape.setLayoutY(originalLayoutY + deltaY);
        }
    }

    @Override
    public void handleMouseReleased(MouseEvent event, DrawingPane pane) {
        if (isDragging && selectedShape != null && wasDragged) {
            
            double finalX = selectedShape.getLayoutX();
            double finalY = selectedShape.getLayoutY();

            if (originalLayoutX != finalX || originalLayoutY != finalY) {
                Command moveCommand = new MoveShapeCommand(selectedShape, originalLayoutX, originalLayoutY, finalX, finalY);
                pane.executeCommand(moveCommand);
            }

            selectedShape = null;
            isDragging = false;
        }
    }

    @Override
    public void handleMouseClicked(MouseEvent event, DrawingPane pane) {
        if (event.isSecondaryButtonDown() && !wasDragged) {
            
            for (int i = pane.getChildren().size() - 1; i >= 0; i--) {
                Node node = pane.getChildren().get(i);
                if (node.getBoundsInParent().contains(event.getX(), event.getY())) {
                    pane.removeShapeWithCommand(node);
                    break;
                }
            }
        }
    }
}