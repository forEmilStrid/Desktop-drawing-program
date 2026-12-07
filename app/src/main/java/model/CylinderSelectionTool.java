package model;

import java.awt.Shape;
import java.awt.geom.Ellipse2D;

import javax.swing.JPanel;

public class CylinderSelectionTool extends SelectionTool {

  public CylinderSelectionTool(Canvas canvas, ChangeManager changeManager, OverlayManager overlayManager,
      JPanel canvasPanel) {
    super(canvas, changeManager, overlayManager, canvasPanel);
  }
  
  @Override
  protected Shape getShape(float recX, float recY, float dx, float dy) {
    return new Ellipse2D.Float(recX, recY, dx, dy);
  }
}
