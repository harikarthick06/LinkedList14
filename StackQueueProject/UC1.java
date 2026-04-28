package StackQueueProject;

public class UC1 {
    public static void main(String[] args) {
        MyStack<Integer> stack = new MyStack<>();

        stack.push(70);
        stack.push(30);
        stack.push(56);

        stack.printStack();
    }
}