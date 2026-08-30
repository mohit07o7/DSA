public class queue1 {
    public static class queue {
         int arr[];
         int size;
         int rear;

        queue(int n) {
            arr = new int[n];
            size = n;
            rear=-1;
        }

        public  boolean isEmpty() {
            return rear == -1;
        }
        public  void add(int data){
            if(rear>=size-1){
                System.out.println();
                return;
            }
                rear++;
                arr[rear]=data;

        }
        public  int remove() {
        if(rear<=-1){
            System.out.println("underflow");
            return -1;
        }
            int front=arr[0];
            for (int i = 0; i < rear; i++) {
                arr[i]=arr[i+1];
            }
            rear--;
            return front;

        }
        public  int peek(){
            if(isEmpty()){
                System.out.println("empty");
                return -1;
            }
            return arr[0];
        }
        public void printQueue() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return;
            }
            for (int i = 0; i <= rear; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        queue q = new queue(5);
        q.add(10);
        q.add(20);
        q.add(30);
        q.printQueue(); // Output: 10 20 30

        System.out.println("Removed: " + q.remove()); // Output: Removed: 10
        System.out.println("Peek: " + q.peek());      // Output: Peek: 20
        q.printQueue(); // Output: 20 30
    }
        }

