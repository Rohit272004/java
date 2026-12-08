public class StackBasics{
    static class Stack {
        class Node {
            int data ; 
            Node next = null;

            Node(int data){
                this.data = data ;
                this.next = null;
            }
        }

        static Node head ;

        boolean isEmpty(){
            return head == null ;
        }

        void push(int data){
            Node newNode = new Node(data);
            if(isEmpty()){
                head = newNode ;
            }else {
                newNode.next = head ;
                head = newNode ;
            }
        }

        int pop(){
            if(isEmpty()){
                return -1;
            }
            int val = head.data;
            head = head.next;
            return val;
        }

        int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
        }

        void printStack(){
            Node temp = head;
            while(temp != null){
                System.out.println(temp.data);
                temp = temp.next;
            }
            System.out.println("null");
        }
    }
    public static void main(String args[]){
        Stack s = new Stack();
        s.push(1);
        s.push(2);

        s.push(4); 

        System.out.println(s.peek()); // 4

        s.printStack(); //4 2 1 null
        s.pop();

        s.printStack(); // 2 1 null


    }
}