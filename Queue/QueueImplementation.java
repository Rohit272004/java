
public class QueueImplementation {

    static class Queue {

        static int arr[];
        static int front;
        static int rear;

        Queue(int length) {
            arr = new int[length];
            front = -1;
            rear = -1;
        }

        public boolean isEmpty() {
            return (front == -1 && rear == -1);
        }

        public void add(int data) {

            if (rear == arr.length - 1) {
                System.err.println("The queue is full");
                return;
            }

            if (isEmpty()) {
                front = rear = 0;
            } else {
                rear++;
            }

            arr[rear] = data;
        }

        public int remove() {
            if (isEmpty()) {
                System.err.println("The queue is empty");
                return 0;
            }
            int value = arr[front];
            if (front == rear) {
                front = rear = -1;
            } else {
                front++;
            }
            return value;
        }

        public void printQueue() {
            if(isEmpty()) {
                System.err.println("Queue is empty"); return ;
            }
            for (int i=front ; i <= rear ; i++) {
                System.out.println(arr[i]);
            }
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(3);
        q.add(1);
        q.add(3);
        q.add(4);

        q.add(5);

        q.printQueue();

        q.remove();
        q.remove();
        q.remove();

        q.add(7);
        System.err.println("---------");
        q.printQueue();
    }
}
