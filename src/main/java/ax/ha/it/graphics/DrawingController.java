
package ax.ha.it.graphics;

import ax.ha.it.graphics.states.PolylineState;
import ax.ha.it.graphics.states.RectangleState;
import javafx.fxml.FXML;

/**
 * Controller part of MVC architecture.
 * @author joakim
 */
public class DrawingController {

    @FXML
    private DrawingPane drawingPane;

    public void initialize() {
        drawingPane.setDrawingState(new PolylineState());
    }

    @FXML
    private void drawPolyline() {
        drawingPane.setDrawingState(new PolylineState());
    }

    @FXML
    private void drawRectangle() {
        drawingPane.setDrawingState(new RectangleState());
    }

    @FXML
    private void clear() {
        drawingPane.clear();
    }

    @FXML
    private void undo() {
        drawingPane.undo();
    }

    @FXML
    private void redo() {
        drawingPane.redo();
    }
}
