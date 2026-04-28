public class UC8
{
    public static void main(String[] args) {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.append(56);
        list.append(30);
        list.append(70);

        list.insertAfter(30, 40);

        list.printList();
    }
}