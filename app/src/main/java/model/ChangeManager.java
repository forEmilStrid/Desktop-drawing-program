package model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.image.BufferedImage;
import java.util.ArrayDeque;
import java.util.Deque;

public class ChangeManager {
  private Deque<Command> undoStack = new ArrayDeque<>();
  private Deque<Command> redoStack = new ArrayDeque<>();
  private Canvas groundCanvas,canvas;
  private int undoStackSize, redoStackSize;

  public ChangeManager(Canvas canvas, int undoStackSize, int redoStackSize) {
    this.canvas = canvas;
    this.undoStackSize = undoStackSize;
    this.redoStackSize = redoStackSize;
    groundCanvas = canvas.deepCopyCanvas();
  }

  public void redraw() {
    Shape clip = canvas.getClip();
    canvas.resetClip();
    canvas.clear();
    canvas.overWriteCanvas(groundCanvas);

    for (Command cmd : undoStack.reversed()) {
      cmd.draw(canvas);
    }

    canvas.setClip(clip);
  }

  private void addToRedoStack(Command cmd) {
    redoStack.push(cmd);

    if (redoStack.size() > redoStackSize) {
      redoStack.removeLast();
    }
  }

  private void addChange(Command command) {
    undoStack.push(command);

    if (undoStack.size() > undoStackSize) {
      Command inActiveChange = undoStack.pollLast();
      inActiveChange.draw(groundCanvas);
    }
  }


  public void addNewChange(Command command) {
    addChange(command);
    redoStack.clear();
  }

  public void undo() {
    if (!undoStack.isEmpty()) {
      Command unDoneCommand = undoStack.pop();
      addToRedoStack(unDoneCommand);
      redraw();
    }
  }

  public void redo() {
    if (!redoStack.isEmpty()) {
      Command reDoneCommand = redoStack.pop();
      addChange(reDoneCommand);
      redraw();
    }
  }

  @Override
  public String toString() {
    return String.format("Undo Stack: %s Redo Stack: %s", undoStack.toString(), redoStack.toString());
  }
}
