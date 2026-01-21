public class QueueArray {
   private int[] arr;
   private int size;
   private int rear;
   private int front;

   public QueueArray(int capacity){
       arr = new int[capacity];
       size = 0;
       front = 0;
       rear = -1;
   }
   public void enqueue(int value){
       if (size == arr.length){
           resize();
       }
       rear++;
       arr[rear] = value;
       size++;
       System.out.println(value + " Enqueued");
   }

   public int dequeue(){
       if (isEmpty()){
           System.out.println("Queue Underflow");
           return -1;
       }
       int removed = arr[front];
       for(int i = 0; i<rear;i++){
           arr[i] = arr[i+1];
       }
       rear--;
       size--;

       return removed;
   }

   public int peek(){
       if(isEmpty()){
           return -1;
       }
       return arr[front];
   }
   public boolean isEmpty(){
       return size==0;
   }
   public void resize(){
       int newSize = arr.length * 2;
       int[] newArr = new int[newSize];

       for (int i = 0 ; i<arr.length;i++){
           newArr[i] = arr[i];
       }
       arr=newArr;
       System.out.println("Queue resized to " + newSize);
   }
   public void printQueue(){
       System.out.println("Queue: ");
       for (int i = 0 ; i< rear;i++){
           System.out.print(arr[i] + " ");
       }
       System.out.println();
   }

   public void findMax(){
       int max = arr[0];
       for (int i = 0;i<rear;i++){
           if(arr[i]>max)
               max = arr[i];

       }
       System.out.println("Max Element: " + max);
   }
    public void findMin(){
        int min = arr[0];
        for (int i = 0;i<rear;i++){
            if(arr[i]<min)
                min = arr[i];

        }
        System.out.println("Min Element: " + min);
    }
}