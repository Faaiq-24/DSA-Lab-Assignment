public class Main {
    public static void main(String[] args) {

        System.out.println("Implementation using Array");
        QueueArray Queue = new QueueArray(3);

        Queue.enqueue(10);
        Queue.enqueue(20);
        Queue.enqueue(30);
        Queue.enqueue(40);

        System.out.println("Implementation using Linked List");
        QueueLL Queue1 = new QueueLL();

        Queue1.enqueue(10);
        Queue1.enqueue(20);
        Queue1.enqueue(30);
        Queue1.enqueue(40);

        System.out.println("Removed: "+ Queue1.dequeue());;

    }
}