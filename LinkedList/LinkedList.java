public class LinkedList{
    public static class Node{
        int data ;
        Node next ;
        Node(int data){
            this.data = data ;
            this.next = null;
        }
    }
    public static int listLength;
    public static Node head ;
    public static Node tail;

    public void addFirstNode(int data){
        Node newNode = new Node(data);
        listLength++;
        if(head == null){
            head = tail = newNode;
            return ;
        }
        newNode.next = head;
        head = newNode;

    }

    public void addLastNode(int data){
        Node newNode = new Node(data);
        listLength++;
        if(head == null){
            tail = head = newNode;
            return ;
        }
        tail.next = newNode;
        tail = newNode;
    }

    public void removeFirstNode(){
        head = head.next;
    }

    public void removeLastNode(){
        tail.next = tail;
        tail = head.next;
    }
    public void printLinkedList(){
        Node temp = head ;
        while(temp != null){
            System.out.print(temp.data + "-->");
            temp = temp.next;
        }
        System.out.print("null ");
    }
    public static void main(String args[]){
        LinkedList list = new LinkedList();
        list.addFirstNode(1);
        list.addFirstNode(2);
        list.addFirstNode(3);
        list.addFirstNode(4);
        list.addFirstNode(5);
        list.addFirstNode(6);

        list.addLastNode(9);

        list.printLinkedList();
        System.out.println("");

        list.removeFirstNode();
        list.printLinkedList();
        // System.out.println("");
        // System.out.println(head.data );
        // System.out.println(tail.data );
        // System.out.println(head.next );
        // System.out.println(listLength);
    }
}
