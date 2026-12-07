package model;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;

public class PenTool extends DrawTool implements HasColor, HasThickness {

  public PenTool(Canvas canvas, ChangeManager changeManager, OverlayManager overlayManager, JPanel canvasPanel) {
    super(canvas, changeManager, overlayManager, canvasPanel);
    setThickness(5.0f);
    setColor(Color.BLACK);
  }

  @Override
  public void setColor(Color c) {
    color = c;
  }

  @Override
  public void setThickness(float thickness) {
    brush = new BasicStroke(thickness);
  }

  @Override
  public float getThickness() {
    return brush.getLineWidth();
  }

  @Override
  public Color getColor() {
    return color;
  }

  @Override
  public String toString() {
    return "Pen";
  }
}
