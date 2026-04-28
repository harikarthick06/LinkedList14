

public class MyLinkedList<T> {
    Node<T> head;
    Node<T> tail;

    public void add(T data) {
        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }

    public void append(T data) {
        Node<T> newNode = new Node<>(data);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void insertAfter(T key, T data) {
        Node<T> temp = head;

        while (temp != null) {
            if (temp.data.equals(key)) {
                Node<T> newNode = new Node<>(data);
                newNode.next = temp.next;
                temp.next = newNode;

                if (temp == tail) {
                    tail = newNode;
                }
                return;
            }
            temp = temp.next;
        }
    }

    public T pop() {
        if (head == null) {
            return null;
        }

        T deletedData = head.data;
        head = head.next;

        if (head == null) {
            tail = null;
        }

        return deletedData;
    }

    public T popLast() {
        if (head == null) {
            return null;
        }

        if (head.next == null) {
            T deletedData = head.data;
            head = null;
            tail = null;
            return deletedData;
        }

        Node<T> temp = head;

        while (temp.next != tail) {
            temp = temp.next;
        }

        T deletedData = tail.data;
        temp.next = null;
        tail = temp;

        return deletedData;
    }

    public Node<T> search(T key) {
        Node<T> temp = head;

        while (temp != null) {
            if (temp.data.equals(key)) {
                return temp;
            }
            temp = temp.next;
        }

        return null;
    }

    public void delete(T key) {
        if (head == null) {
            return;
        }

        if (head.data.equals(key)) {
            pop();
            return;
        }

        Node<T> temp = head;

        while (temp.next != null) {
            if (temp.next.data.equals(key)) {
                if (temp.next == tail) {
                    tail = temp;
                }
                temp.next = temp.next.next;
                return;
            }
            temp = temp.next;
        }
    }

    public int size() {
        int count = 0;
        Node<T> temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    public void printList() {
        Node<T> temp = head;

        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" -> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }
}