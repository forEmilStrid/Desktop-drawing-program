package model;

public interface Command {
  void draw(Canvas canvas);

  public default boolean ignoresRedraw() {
    return false;
  }
}
