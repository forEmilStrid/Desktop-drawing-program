package model;

import java.awt.event.MouseAdapter;

public class SelectionScaler extends CanvasMouseAdapter {

  Selection sel;

  public SelectionScaler(Selection sel) {
    this.sel = sel;
  }

}
