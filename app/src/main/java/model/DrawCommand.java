package model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.geom.Path2D;
import java.awt.image.BufferedImage;
import java.util.List;

public class DrawCommand implements Command {
  private Path2D data;
  private Color color;
  private Stroke brush;
  private Shape clip;

  public DrawCommand(Path2D data, Color color, Shape clip, Stroke brush) {
    this.data = data;
    this.color = color;
    this.brush = brush;
    this.clip = clip;
  }

  @Override
  public void draw(Canvas canvas) {
    canvas.drawShape(data, brush, color, clip);
  }

}
