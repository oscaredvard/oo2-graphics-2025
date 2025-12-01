
package ax.ha.it.graphics.states;

import ax.ha.it.graphics.DrawingPane;
import javafx.scene.input.MouseEvent;

/**
 * State interface for the State design pattern.
 * Each drawing state implements this interface to handle mouse events.
 */
public interface DrawingState {

    void handleMousePressed(MouseEvent event, DrawingPane pane);

    void handleMouseMoved(MouseEvent event, DrawingPane pane);

    void handleMouseReleased(MouseEvent event, DrawingPane pane);

    void handleMouseClicked(MouseEvent event, DrawingPane pane);

    void handleMouseDragged(MouseEvent event, DrawingPane pane);
}