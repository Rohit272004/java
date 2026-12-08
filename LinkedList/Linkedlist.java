public class Linkedlist{
    public static class Node {
        int data ;
        Node nextNode ;

        Node(int data){
            this.data = data ;
            this.nextNode = null;
        }
    }
    public static Node head ;
    public static Node tail ;
    public static int nodeCount;

    //add Node from the start
    public void addFirstNode(int data){
        Node newNode = new Node(data);
        nodeCount++;
        if(head == null){
            head = tail = newNode ;
        }
        newNode.nextNode = head ;
        head = newNode;
    }

    //add Node at the last
    public void addLastNode(int data){
        Node newNode = new Node(data);
        nodeCount++;
        if(head == null){
            head = tail = newNode ;
            return ;
        }
        tail.nextNode = newNode ;
        tail = newNode ;
    }

    //Delete the node 
    public void deleteNode(int position){
        Node previous = head ;
        if(nodeCount != 0 ){
            for(int i = 1 ; i < position -1 ; i++){
                previous = previous.nextNode;
            }
            // previous.nextNode = temp.nextNode ;
            previous.nextNode = previous.nextNode.nextNode;
            nodeCount--;
        }
    }

    public int findKey(int key){
        Node temp = head ;
        for(int i = 1 ; i <= nodeCount ; i++){
            if(temp.data == key ) return i;
            temp = temp.nextNode;
        }
        return -1;
    }

    public void reverseLinkedList(){
        Node curr = head;
        Node prev = null;
        Node next ;
        while(curr!= null){
            next = curr.nextNode;
            curr.nextNode = prev;
            prev = curr ;
            curr = next;
        }
        head = prev;
    }

    //print the linkedList
    public void printLinkedList(){
        Node temp = head ;
        while(temp != null){
            System.out.print(temp.data + "-->");
            temp = temp.nextNode;
        }
        System.out.print("null");
        System.out.println("");
    }

    public Node findMiddleNode(Node head){
        Node slow = head ;
        Node fast = head ;
        while(fast != null && fast.nextNode != null){
            slow = slow.nextNode;
            fast = fast.nextNode.nextNode;
        }
        return slow ;
    }
    public boolean checkPalindrone(){
        //find MiddleNode
        Node middleNode = findMiddleNode(head);

        //Reverse the second half 
        Node current = middleNode;
        Node prev = null;
        Node next ;
        while(current != null){
            next = current.nextNode ;
            current.nextNode = prev;
            prev = current;
            current = next;
        }

        //check each value in left and right half
        Node right = prev ;
        Node left = head ;

        while(right != null){
            if(left.data != right.data) return false; //return false if value does not match
            left = left.nextNode;
            right = right.nextNode;
        }

        //Make the linklist back to normal
        current = prev ;
        prev = null;
        while(current != null){
            next = current.nextNode;
            current.nextNode = prev;
            prev = current ;
            current = next ;
        }
        return true ;
    }
    public static void main(String args[]){
        Linkedlist list = new Linkedlist();
        list.addLastNode(1);
        list.addLastNode(2);
        list.addLastNode(3);
        list.addLastNode(2);
        list.addLastNode(1);

        // System.out.println(list.findKey(3));

        list.printLinkedList();

        // list.deleteNode(3);
        // list.printLinkedList();

        // System.out.println(list.findKey(3));

        list.reverseLinkedList();

        list.printLinkedList();


        System.out.println(list.checkPalindrone());
        list.printLinkedList();

    }
}