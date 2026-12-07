package model;

import java.awt.Color;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

public class ToolFactory {

  Canvas canvas;
  ChangeManager changeManager;
  JPanel canvasPanel;
  OverlayManager overlayManager;


  public ToolFactory(Canvas canvas, ChangeManager changeManager, JPanel canvasPanel, OverlayManager overlayManager) {
    this.canvas = canvas;
    this.changeManager = changeManager;
    this.canvasPanel = canvasPanel;
    this.overlayManager = overlayManager;
  }

  public Tool createTool(String tool, float thickness, Color color) {
    switch (tool) {
      case "pen": {
        var pen = new PenTool(canvas, changeManager, overlayManager, canvasPanel); 
        pen.setThickness(thickness);
        pen.setColor(color);
        return pen;
      }
      case "eraser": {
        var eraser = new EraserTool(canvas, changeManager, overlayManager, canvasPanel);
        eraser.setThickness(thickness);
        return eraser;
      }
      default: return new PenTool(canvas, changeManager, overlayManager, canvasPanel);
    }
  }

  public Tool createTool(String tool, float thickness) {
    switch (tool) {
      case "pen": {
        var pen = new PenTool(canvas, changeManager, overlayManager, canvasPanel); 
        pen.setThickness(thickness);
        return pen;
      }
      case "eraser": {
        var eraser = new EraserTool(canvas, changeManager, overlayManager, canvasPanel);
        eraser.setThickness(thickness);
        return eraser;
      }
      default: return new PenTool(canvas, changeManager, overlayManager, canvasPanel);
    }
  }

  public Tool createTool(String tool) {
    switch (tool) {
      case "pen": {
        return new PenTool(canvas, changeManager, overlayManager, canvasPanel);
      }
      case "eraser": {
        return new EraserTool(canvas, changeManager, overlayManager, canvasPanel);
      }
      case "recSelector": {
        return new RectangleSelectionTool(canvas, changeManager, overlayManager, canvasPanel);
      }
      case "cylSelector": {
        return new CylinderSelectionTool(canvas, changeManager, overlayManager, canvasPanel);
      }
      default: return new PenTool(canvas, changeManager, overlayManager, canvasPanel);
    }
  }
}
