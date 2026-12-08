
import java.util.*;

public class QueueUsingStacks {

    static class Queue {

        Stack<Integer> s1 = new Stack<>();
        Stack<Integer> s2 = new Stack<>();

        public void add(int value) {

            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            s1.push(value);

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }

        public int remove() {
            if (s1.isEmpty()) {
                System.out.print("Queue is empty");
                return 0;
            }
            return s1.pop();
        }

        public void printQueue() {
            while (!s1.isEmpty()) {
                System.out.println(s1.peek());
                s2.push(s1.pop());
            }
            while (!s2.isEmpty()) {

                s1.push(s2.pop());
            }
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(3);
        q.add(4);

        q.remove();
        q.printQueue();
    }
}


// O(1) operations  (imagine s1 and s2 as input and output)
// class MyQueue {

//     Stack<Integer> s1 = new Stack<>();
//     Stack<Integer> s2 = new Stack<>();

//     public MyQueue() {
//     }

//     public void push(int value) {
//         s1.push(value);
//     }

//     public int pop() {
//         move();

//         return s2.pop();
//     }

//     public int peek() {
//         move();

//         return s2.peek();
//     }

//     public boolean empty() {
//         return s1.isEmpty() && s2.isEmpty();
//     }

//     private void move() {
//         if (s2.isEmpty()) {
//             while (!s1.isEmpty()) {
//                 s2.push(s1.pop());
//             }
//         }
//     }
// }