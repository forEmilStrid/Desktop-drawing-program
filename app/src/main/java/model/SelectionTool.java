package model;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Shape;
import java.awt.geom.GeneralPath;
import java.awt.geom.Path2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

public abstract class SelectionTool extends CanvasTool {

  protected int startX;
  protected int startY;
  
  public SelectionTool(Canvas canvas, ChangeManager changeManager, OverlayManager overlayManager, JPanel canvasPanel) {
    super(canvas, changeManager, overlayManager, canvasPanel);
  }

  private void resetSelection() {
    canvas.resetClip();
    overlayManager.clear();
    changeManager.redraw();
    overlayManager.redrawItems();
  }

  private Shape getSelection(int x, int y) {
    float recX = Math.min(startX, x);
    float recY = Math.min(startY, y);
    float dx = (float) Math.abs(startX - x);
    float dy = (float) Math.abs(startY - y);
    return getShape(recX, recY, dx, dy);
  }

  @Override
  public void onMouseReleased(int x, int y, int lastX, int lastY) {
    changeManager.redraw();

    Shape sel = getSelection(x, y);

    if (!sel.getBounds().isEmpty()) {
      overlayManager.clear();
      overlayManager.addItem(new Selection(canvas, changeManager, sel));
      changeManager.redraw();
      overlayManager.redrawItems();
    }
  }

  @Override
  public void onMouseBeginDragg(int x, int y, int lastX, int lastY) {
    startX = x;
    startY = y;

    if (!canvas.insideClip(x, y) && canvasPanel.contains(x, y)) {
      resetSelection();
    }
  }

  @Override
  public void onMouseDragged(int x, int y, int lastX, int lastY) {
    changeManager.redraw();
    canvas.drawSelectionBorder(getSelection(x, y));
  }

  @Override
  public void onMouseClicked(int x, int y, int lastX, int lastY) {
    if (!canvas.insideClip(x, y) && canvasPanel.contains(x, y)) {
      resetSelection();
    }
  }

  @Override
  public void onMouseEntered(int x, int y, int lastX, int lastY) {
    canvasPanel.setCursor(new Cursor(Cursor.CROSSHAIR_CURSOR));
  }

  @Override
  public void onMouseExited(int x, int y, int lastX, int lastY) {
    canvasPanel.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
  }

  protected abstract Shape getShape(float recX, float recY, float dx, float dy);
}
