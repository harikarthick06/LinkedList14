public class UC9 {
    public static void main(String[] args) {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.append(56);
        list.append(30);
        list.append(40);
        list.append(70);

        list.delete(40);

        list.printList();
        System.out.println("Size of LinkedList: " + list.size());
    }
}