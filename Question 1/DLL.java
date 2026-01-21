public class DLL {

    Node head,tail;

    DLL(){
        head = null;
        tail = null;
    }
    class Node{
        int data;
        Node prev;
        Node next;

        Node(int datap){
            this.data = datap;
            this.prev = null;
            this.next = null;
        }
    }

    public void addFirst(int data){//Time Complexity: O(1)
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    public void addLast(int data){ //Time Complexity: O(1)
        Node newNode = new Node(data);
        if (head == null){
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    public void printForward(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println(" Null");
    }
    public void printBackwards(){
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.prev;
        }
        System.out.println(" Null");
    }

    public void deleteFirst(){//Time Complexity: O(1)
        if (head == null){
            System.out.println("List empty! nothing to delete");
            return;
        }

        if (head == tail){
            head = tail = null;
            return;
        }

        head = head.next;
        head.prev = null;
    }
    public void deleteLast(){  //Time Complexity: O(1)
        if (head == null){
            System.out.println("List empty! nothing to delete");
            return;
        }

        if (head == tail){
            head = tail = null;
            return;
        }

        tail = tail.prev;
        tail.next = null;
    }
    // Delete a node by value
    public void deleteByValue(int value) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;

        // Case 1: delete head
        if (temp.data == value) {
            head = head.next;
            if (head != null) head.prev = null;
            System.out.println(value + " deleted.");
            return;
        }

        // Traverse to find node
        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Value not found.");
            return;
        }


        // Update tail if last node is being deleted
        if (temp.next == null) {
            tail = temp.prev;
        }


        // Update links
        if (temp.next != null) temp.next.prev = temp.prev;
        if (temp.prev != null) temp.prev.next = temp.next;

        System.out.println(value + " deleted.");
    }



    public void deleteBeforeValue(int value){ //Time Complexity: O(n)
        if (head == null){
            System.out.println("List is empty!");
            return;
        }
        Node temp = head;

        while(temp != null && temp.data != value ){
            temp = temp.next;
        }

        if (temp == null){
            System.out.println("Value not found");
            return;
        }
        if (temp.prev == null){
            System.out.println("No node exists before this value");
            return;
        }

        System.out.println(temp.prev.data + " Deleted from the list");

        if (temp.prev.prev == null){
            temp.prev = null;
            head = temp;
            return;
        }

        temp.prev.prev.next = temp;
        temp.prev = temp.prev.prev;
    }
    public void deleteAfterValue(int value) { //Time Complexity: O(n)
       if(head == null){
           System.out.println("List is empty!");
           return;
       }

       Node temp = head;

       while (temp != null && temp.data != value){
            temp = temp.next;
       }
       if (temp == null){
           System.out.println("Value not found");
           return;
       }
       if(temp.next == null){
           System.out.println("No Node exists after this value!");
           return;
       }

        System.out.println(temp.next.data + " Deleted from the list.");

       if (temp.next.next == null){
           temp.next = null;
           tail = temp;
           return;
       }

       temp.next.next.prev = temp;
       temp.next = temp.next.next;
    }
    public void findMax(){//Time Complexity: O(n)
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        int Max = head.data;
        Node currNode = head.next;
        while(currNode != null){
            if(currNode.data > Max){
                Max = currNode.data;
            }
            currNode = currNode.next;

        }
        System.out.println(Max + " is the maximum element");
    }
    public void findMin(){  //Time Complexity: O(n)
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        int Min = head.data;
        Node currNode = head.next;
        while(currNode != null){
            if(currNode.data < Min){
                Min = currNode.data;
            }
            currNode = currNode.next;

        }
        System.out.println(Min + " is the minimum element");
    }

}
