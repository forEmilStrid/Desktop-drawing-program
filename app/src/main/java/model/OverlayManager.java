package model;

import java.awt.Shape;
import java.util.ArrayDeque;
import java.util.Deque;

public class OverlayManager {
  private Canvas canvas;
  private Deque<OverlayItem> overlayItems = new ArrayDeque<>();

  public OverlayManager(Canvas canvas) {
    this.canvas = canvas;
  }

  public void clear() {
    overlayItems.clear();
  }

  public void addItem(OverlayItem item) {
    overlayItems.push(item);
  }

  public void removeItem(OverlayItem item) {
    if (!overlayItems.isEmpty()) {
      overlayItems.pop();
    }
  }

  public void redrawItems() {
    System.out.println("redrawig" + overlayItems);
    Shape clip = canvas.getClip();
    canvas.resetClip();
    for (OverlayItem item : overlayItems.reversed()) {
      item.draw();
    }
    canvas.setClip(clip);
  }
}
