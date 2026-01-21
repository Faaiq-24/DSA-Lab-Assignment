public class Main {
    public static void main(String[] args) {
    DLL List = new DLL();

    List.addFirst(10);
    List.addFirst(20);
    List.addLast(30);
    List.addLast(40);
    List.addLast(5);
    List.addLast(50);

    List.printForward();
    List.printBackwards();

    //deleting first and last nodes
    List.deleteFirst();
    List.deleteLast();

    //deleting by value
    List.deleteByValue(20);
    List.deleteBeforeValue(30);
    List.deleteAfterValue(20);

    List.findMax();
    List.findMin();

    }
}