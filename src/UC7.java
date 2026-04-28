

public class UC7 {
    public static void main(String[] args) {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.append(56);
        list.append(30);
        list.append(70);

        Node<Integer> result = list.search(30);

        if (result != null) {
            System.out.println("Node found with value: " + result.data);
        } else {
            System.out.println("Node not found");
        }
    }
}