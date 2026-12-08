
public class CircularQueueBasics {

    static class CircularQueue {

        static int arr[];
        static int size;
        static int front;
        static int rear;

        CircularQueue(int length) {
            arr = new int[length];
            size = length;
            front = -1;
            rear = -1;
        }

        public boolean isEmpty() {
            return (front == -1 && rear == -1);
        }

        public void add(int data) {

            if (rear == arr.length - 1 && front == 0 || rear + 1 == front) {
                System.err.println("The queue is full");
                return;
            }

            if (isEmpty()) {
                front = rear = 0;
            } else {
                rear = (rear + 1) % size;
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
                front = (front + 1) % size;
            }
            return value;
        }

        public void printQueue() {

            if (isEmpty()) {
                System.err.println("Queue is empty");
                return;
            }

            int i = front;

            do {
                System.out.println(arr[i]);
                i = (i + 1) % size;

            } while (i != (rear + 1) % size);
        }
    }

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(3);
        q.add(1);
        q.add(3);
        q.add(4);

        q.remove();
        q.add(5);

        q.printQueue();

        q.remove();

        q.add(7);
        System.err.println("---------");
        q.printQueue();
    }

}
