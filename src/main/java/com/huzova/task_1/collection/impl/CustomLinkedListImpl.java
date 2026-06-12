package com.huzova.task_1.collection.impl;

import com.huzova.task_1.collection.CustomLinkedList;
import com.huzova.task_1.exception.EmptyListException;
import com.huzova.task_1.exception.ListIndexOutOfBoundsException;

public class CustomLinkedListImpl<T> implements CustomLinkedList<T> {

  private Node<T> head;
  private Node<T> tail;

  @Override
  public void addFirst(T element) {
    Node<T> newNode = new Node<>(element, head);

    if (head == null) {
      tail = newNode;
    } else {
      head.prev = newNode;
    }

    head = newNode;
  }

  @Override
  public void addLast(T element) {

    if (head == null) {
      Node<T> firstNode = new Node<>(element);
      head = firstNode;
      tail = firstNode;
    } else {
      Node<T> nextNode = new Node<>(tail, element);
      tail.next = nextNode;
      tail = nextNode;
    }
  }

  @Override
  public void add(int index, T element) {

    if (head == null) {
      throw new EmptyListException();
    }

    Node<T> currentNode = getNodeByIndex(index);

    Node<T> newNode = new Node<>(currentNode.prev, element, currentNode);
    if (currentNode.prev != null) {
      currentNode.prev.next = newNode;
    } else {
      head = newNode;
    }

    currentNode.prev = newNode;

  }

  @Override
  public T getFirst() {
    if (head == null) {
      throw new EmptyListException();
    }

    return head.value;
  }

  @Override
  public T getLast() {
    if (head == null) {
      throw new EmptyListException();
    }
    return tail.value;
  }

  @Override
  public T get(int index) {

    if (head == null) {
      throw new EmptyListException();
    }

    Node<T> currentNode = getNodeByIndex(index);

    return currentNode.value;
  }

  @Override
  public T removeFirst() {
    if (head == null) {
      throw new EmptyListException();
    }

    T result = head.value;
    head = head.next;

    if (head == null) {
      tail = null;
    } else {
      head.prev = null;
    }

    return result;
  }

  @Override
  public T removeLast() {
    if (head == null) {
      throw new EmptyListException();
    }

    T result = tail.value;
    tail = tail.prev;

    if (tail == null) {
      head = null;
    } else {
      tail.next = null;
    }


    return result;
  }

  @Override
  public T remove(int index) {

    if (head == null) {
      throw new EmptyListException();
    }

    Node<T> currentNode = getNodeByIndex(index);

    T result = currentNode.value;

    if (currentNode == head) {
      return removeFirst();
    } else if (currentNode == tail) {
      return removeLast();
    } else {
      currentNode.prev.next = currentNode.next;
      currentNode.next.prev = currentNode.prev;
    }

    return result;
  }

  @Override
  public int size() {
    int count = 0;
    Node<T> nextNode = head;

    while (nextNode != null) {
      count++;
      nextNode = nextNode.next;
    }

    return count;
  }

  private Node<T> getNodeByIndex(int index){

    int listSize = size();
    Node<T> currentNode;
    int indexCount;

    if (index < 0 || index >= listSize) {
      throw new ListIndexOutOfBoundsException(index, listSize);
    }

    if (index < listSize / 2) {
      currentNode = head;
      indexCount = 0;

      while (index != indexCount) {
        indexCount++;
        currentNode = currentNode.next;
      }
    } else {
      currentNode = tail;
      indexCount = listSize - 1;

      while (index != indexCount) {
        indexCount--;
        currentNode = currentNode.prev;

      }
    }
    return currentNode;
  }

  private static class Node<T> {

    private Node<T> prev;
    private Node<T> next;
    private T value;

    public Node(Node<T> prev, T value, Node<T> next) {
      this.prev = prev;
      this.value = value;
      this.next = next;
    }

    public Node(T value) {
      this.value = value;
    }

    public Node(Node<T> prev, T value) {
      this.prev = prev;
      this.value = value;
    }

    public Node(T value, Node<T> next) {
      this.value = value;
      this.next = next;
    }
  }
}
