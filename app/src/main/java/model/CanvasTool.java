package model;

import java.awt.image.BufferedImage;

import javax.swing.JPanel;

public class CanvasTool implements Tool {
  protected Canvas canvas;
  protected ChangeManager changeManager;
  protected JPanel canvasPanel;
  protected OverlayManager overlayManager;

  public CanvasTool(Canvas canvas, ChangeManager changeManager, OverlayManager overlayManager, JPanel canvasPanel) {
    this.canvas = canvas;
    this.changeManager = changeManager;
    this.canvasPanel = canvasPanel;
    this.overlayManager = overlayManager;
  }

}
