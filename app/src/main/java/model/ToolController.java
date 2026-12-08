package model;

import java.awt.Color;
import java.awt.Point;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

import javax.swing.JPanel;

public class ToolController extends CanvasMouseAdapter {

  private Tool tool;
  private JPanel panel;

  public ToolController(Tool startingTool, JPanel panel) {
    this.panel = panel;
    tool = startingTool;
  }

  public void printTool() {
    System.out.println(tool.toString());
  }

  public void setTool(Tool tool) {
    this.tool = tool;
  }

  public void setColor(Color color) {
    ((HasColor) tool).setColor(color);
  }

  public void setThickness(float thickness) {
    ((HasThickness) tool).setThickness(thickness);
  }

  public Color getColor() {
    return ((HasColor) tool).getColor();
  }

  public float getThickness() {
    return ((HasThickness) tool).getThickness();
  }

  @Override
  protected void updateAction(int x, int y, int lastX, int lastY) {
    panel.repaint();
  }

  @Override
  protected void onMouseBeginDragg(int x, int y, int lastX, int lastY) {
    tool.onMouseBeginDragg(x, y, lastX, lastY);
  }
  
  @Override
  protected void onMouseDragged(int x, int y, int lastX, int lastY) {
    tool.onMouseDragged(x, y, lastX, lastY);
  }

  @Override
  protected void onMouseEntered(int x, int y, int lastX, int lastY) {
    tool.onMouseEntered(x, y, lastX, lastY);
  }

  @Override
  protected void onMouseExited(int x, int y, int lastX, int lastY) {
    tool.onMouseExited(x, y, lastX, lastY);
  }

  @Override
  protected void onMouseMoved(int x, int y, int lastX, int lastY) {
    tool.onMouseMoved(x, y, lastX, lastY);
  }

  @Override
  protected void onMousePressed(int x, int y, int lastX, int lastY) {
    tool.onMousePressed(x, y, lastX, lastY);
  }

  @Override
  protected void onMouseClicked(int x, int y, int lastX, int lastY) {
    tool.onMouseClicked(x, y, lastX, lastY);
  }

  @Override
  protected void onMouseReleased(int x, int y, int lastX, int lastY) {
    tool.onMouseReleased(x, y, lastX, lastY);
  }

  @Override
  protected void onMouseWheelMoved(int x, int y, int lastX, int lastY) {
    tool.onMouseWheelMoved(x, y, lastX, lastY);
  }
}
