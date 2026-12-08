
import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueue{

    static class Stack {
        Queue<Integer> q1 = new LinkedList<>();
        Queue<Integer> q2 = new LinkedList<>();

        public boolean isEmpty(){
            return q1.isEmpty() && q2.isEmpty();
        }
        public void push(int value){
            if(!q1.isEmpty()){
                q1.add(value);
            }
            else {
                q2.add(value);
            }
        }
        public int pop(){
            if(isEmpty()){
                System.out.println("Stack is Empty");
                return -1;
            }
            int top = -1;
            if(!q1.isEmpty()){
                while(!q1.isEmpty()){
                    top = q1.remove();
                    if(q1.isEmpty()) break;
                    q2.add(top);
                }
            }
            else {
                while(!q2.isEmpty()){
                    top = q2.remove();
                    if(q2.isEmpty()) break;
                    q1.add(top);
                }
            }
            return top ;
        }
        public int peek(){
            if(isEmpty()){
                System.out.println("Stack is Empty");
                return -1;
            }
            int top = -1;
            if(!q1.isEmpty()){
                while(!q1.isEmpty()){
                    top = q1.remove();
                    q2.add(top);
                }
            }
            else {
                while(!q2.isEmpty()){
                    top = q2.remove();
                    q1.add(top);
                }
            }
            return top ;
        }

        public void printStack(){
            if(isEmpty()){
                System.out.println("Stack is Empty");
            }
            int top = -1;
            if(!q1.isEmpty()){
                while(!q1.isEmpty()){
                    top = q1.remove();
                    q2.add(top);
                }
                while(!q2.isEmpty()){
                    top = q2.remove();
                    System.out.println(top);
                    q1.add(top);
                }
            }
            else {
                while(!q2.isEmpty()){
                    top = q2.remove();
                    q1.add(top);
                }
                 while(!q1.isEmpty()){
                    top = q1.remove();
                    System.out.println(top);
                    q2.add(top);
                }
            }
        }
    }

    public static void main(String[] args) {
        Stack  s = new Stack();
        s.push(1);
        s.push(2);
        s.push(4);
    }

}
