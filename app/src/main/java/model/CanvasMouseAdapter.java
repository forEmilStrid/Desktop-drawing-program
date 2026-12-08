package model;

import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;


public abstract class CanvasMouseAdapter extends MouseAdapter {

  private static final double CLICK_DISTANCE = 3.0;

  private int lastX;
  private int lastY;
  private boolean dragging = false;
  private Point pressedPoint;

  private void update(int x, int y) {
    lastX = x;
    lastY = y;
    updateAction(lastX, lastY, x, y);
  }

  @Override
  public void mouseClicked(MouseEvent e) {
    int x = e.getX();
    int y = e.getY();
    onMouseClicked(lastX, lastY, x, y);
    update(x, y);
  }

  @Override
  public void mousePressed(MouseEvent e) {
    int x = e.getX();
    int y = e.getY();
    pressedPoint = e.getPoint();
    onMousePressed(lastX, lastY, x, y);
    update(x, y);
  }

  @Override
  public void mouseDragged(MouseEvent e) {
    int x = e.getX();
    int y = e.getY();
    if (!dragging) {
      onMouseBeginDragg(lastX, lastY, x, y);
      dragging = true;
    }
    else {
      onMouseDragged(lastX, lastY, x, y);
    }
    update(x, y);
  }

  @Override
  public void mouseEntered(MouseEvent e) {
    int x = e.getX();
    int y = e.getY();
    onMouseEntered(lastX, lastY, x, y);
    update(x, y);
  }

  @Override
  public void mouseExited(MouseEvent e) {
    int x = e.getX();
    int y = e.getY();
    onMouseExited(lastX, lastY, x, y);
    update(x, y);
  }

  @Override
  public void mouseMoved(MouseEvent e) {
    int x = e.getX();
    int y = e.getY();
    onMouseMoved(lastX, lastY, x, y);
    update(x, y);
  }

  @Override
  public void mouseReleased(MouseEvent e) {
    int x = e.getX();
    int y = e.getY();
    if (pressedPoint != null && pressedPoint.distance(e.getPoint()) >= CLICK_DISTANCE) {
      onMouseReleased(lastX, lastY, x, y);
    }
    dragging = false;
    pressedPoint = null;
    update(x, y);
  }

  @Override
  public void mouseWheelMoved(MouseWheelEvent e) {
    int x = e.getX();
    int y = e.getY();
    onMouseWheelMoved(lastX, lastY, x, y);
    update(x, y);
  }

  protected void updateAction(int x, int y, int lastX, int lastY) {};
  protected void onMouseClicked(int x, int y, int lastX, int lastY) {};
  protected void onMouseDragged(int x, int y, int lastX, int lastY) {};
  protected void onMouseBeginDragg(int x, int y, int lastX, int lastY) {};
  protected void onMouseEntered(int x, int y, int lastX, int lastY) {};
  protected void onMouseExited(int x, int y, int lastX, int lastY) {};
  protected void onMouseMoved(int x, int y, int lastX, int lastY) {};
  protected void onMousePressed(int x, int y, int lastX, int lastY) {};
  protected void onMouseReleased(int x, int y, int lastX, int lastY) {};
  protected void onMouseWheelMoved(int x, int y, int lastX, int lastY) {};
}
