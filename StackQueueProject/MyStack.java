package StackQueueProject;

public class MyStack<T> {
    private MyLinkedList<T> linkedList = new MyLinkedList<>();

    public void push(T data) {
        linkedList.add(data);
    }

    public void printStack() {
        linkedList.printList();
    }
}
