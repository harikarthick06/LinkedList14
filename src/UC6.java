
public class UC6 {
    public static void main(String[] args) {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.append(56);
        list.append(30);
        list.append(70);

        list.popLast();

        list.printList();
    }
}