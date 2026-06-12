package com.huzova.task_1.exception;

public class ListIndexOutOfBoundsException extends CustomListException {
  public ListIndexOutOfBoundsException(int index, int size) {
    super("Invalid index " + index + " for list size " + size);
  }
}
