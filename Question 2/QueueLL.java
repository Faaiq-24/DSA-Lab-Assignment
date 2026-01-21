public class QueueLL {
    private Node front;
    private Node rear;

    class Node{
        int data;
        Node next;

        Node(int datap){
            this.data = datap;
            this.next = null;
        }
    }

    public void enqueue(int value){
        Node newNode = new Node(value);

        if(rear == null){
            front = rear = newNode;
        }
        else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println(value + " enqueued");
    }
    public int dequeue(){
        if (front == null){
            System.out.println("Queue Underflow");
            return -1;
        }
        int removed = front.data;
        front = front.next;

        if (front == null)
            rear = null;

        return removed;
    }
    public int peek() {
        if (front == null)
            return -1;

        return front.data;
    }

    public void findMax(){
        if(front == null){
            System.out.println("No elements in queue");
            return;
        }

        int max = front.data;
        Node temp = front.next;
        while(temp!=null){
            if(temp.data > max)
                max = temp.data;
            temp = temp.next;
        }
        System.out.println("Max: " + max);
    }
    public void findMin(){
        if(front == null){
            System.out.println("No elements in queue");
            return;
        }

        int min = front.data;
        Node temp = front.next;
        while(temp!=null){
            if(temp.data < min)
                min = temp.data;

            temp = temp.next;
        }
        System.out.println("Min: " + min);
    }
}
