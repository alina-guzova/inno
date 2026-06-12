package com.huzova.task_1.exception;

public class EmptyListException extends CustomListException {
  public EmptyListException() {
    super("List is empty");
  }
}
