

public class UC4 {
    public static void main(String[] args) {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.append(56);
        list.append(70);

        list.insertAfter(56, 30);

        list.printList();
    }
}