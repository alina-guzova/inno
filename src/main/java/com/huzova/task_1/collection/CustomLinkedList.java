package com.huzova.task_1.collection;

public interface CustomLinkedList<T> {

  void addFirst(T element);

  void addLast(T element);

  void add(int index, T element);

  T getFirst();

  T getLast();

  T get(int index);

  T removeFirst();

  T removeLast();

  T remove(int index);

  int size();
}
