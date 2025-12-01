package ax.ha.it.graphics.states;

import ax.ha.it.graphics.commands.Command;
import ax.ha.it.graphics.DrawingPane;
import ax.ha.it.graphics.commands.MoveShapeCommand;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Paint;
import javafx.scene.shape.ClosePath;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;

/**
 * State for drawing polylines.
 */
public class PolylineState implements DrawingState {

    private Path currentPath;
    private Node selectedShape;
    private double dragStartX, dragStartY;
    private double originalLayoutX, originalLayoutY;
    private boolean isDragging = false;
    private boolean wasDragged = false;

    private long lastClickTime = 0;
    private static final int DOUBLE_CLICK_INTERVAL = 200; 
    private boolean justHandledDoubleClick = false;

    @Override
    public void handleMousePressed(MouseEvent event, DrawingPane pane) {
        wasDragged = false;

        if (event.isPrimaryButtonDown()) {
            
            long currentTime = System.currentTimeMillis();
            long timeSinceLastClick = currentTime - lastClickTime;

            if (timeSinceLastClick < DOUBLE_CLICK_INTERVAL && currentPath != null) {
                
                justHandledDoubleClick = true;
                finishPolyline(pane);
                lastClickTime = 0; 
                return;
            }

            lastClickTime = currentTime;
            justHandledDoubleClick = false;

            if (currentPath == null) {
                currentPath = new Path();
                currentPath.setFill(Paint.valueOf("WHITE"));
                MoveTo moveTo = new MoveTo(event.getX(), event.getY());
                currentPath.getElements().add(moveTo);
                pane.getChildren().add(currentPath);
            }
            LineTo lineTo = new LineTo(event.getX(), event.getY());
            currentPath.getElements().add(lineTo);
        } else if (event.isSecondaryButtonDown()) {
            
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

    private void finishPolyline(DrawingPane pane) {
        if (currentPath != null) {
            
            if (currentPath.getElements().size() > 1) {
                currentPath.getElements().remove(currentPath.getElements().size() - 1);
            }

            if (currentPath.getElements().size() > 1) {
                currentPath.getElements().remove(currentPath.getElements().size() - 1);
            }

            currentPath.getElements().add(new ClosePath());

            Path completedPath = currentPath;
            currentPath = null;

            pane.getChildren().remove(completedPath);
            pane.addShapeWithCommand(completedPath);
        }
    }

    @Override
    public void handleMouseMoved(MouseEvent event, DrawingPane pane) {
        if (currentPath != null && !currentPath.getElements().isEmpty()) {
            LineTo lineTo = (LineTo) currentPath.getElements().get(
                    currentPath.getElements().size() - 1);
            lineTo.setX(event.getX());
            lineTo.setY(event.getY());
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
        if (event.isSecondaryButtonDown()) {
            if (currentPath != null && !justHandledDoubleClick) {
                finishPolyline(pane);
            } else if (!wasDragged && !justHandledDoubleClick) {
                for (int i = pane.getChildren().size() - 1; i >= 0; i--) {
                    Node node = pane.getChildren().get(i);
                    if (node.getBoundsInParent().contains(event.getX(), event.getY())) {
                        pane.removeShapeWithCommand(node);
                        break;
                    }
                }
            }
        }

        justHandledDoubleClick = false;
    }
}