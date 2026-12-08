

public class SortLinkedList {

    public static class LinkedList {

        static class ListNode {

            int data;
            ListNode next;

            ListNode(int data) {
                this.data = data;
                this.next = null;
            }
        }
        public static ListNode head;
        public static ListNode tail;

        void addListNode(int data) {
            ListNode newListNode = new ListNode(data);
            if (head == null) {
                head = tail = newListNode;
                return;
            }
            tail.next = newListNode;
            tail = newListNode;
        }

        void printLinkedList() {
            ListNode temp = head;
            while (temp != null) {
                System.out.print(temp.data + "-->");
                temp = temp.next;
            }
            System.out.print("null");
            System.out.println("");
        }

        private ListNode findMiddleListNode(ListNode head) {
            ListNode slow = head;
            ListNode fast = head.next;
            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }

        private ListNode merge(ListNode newLeft, ListNode newRight) {
            ListNode mergedLL = new ListNode(-1);
            ListNode temp = mergedLL;

            while (newLeft != null && newRight != null) {
                if (newLeft.data <= newRight.data) {
                    temp.next = newLeft;
                    newLeft = newLeft.next;
                    temp = temp.next;
                } else {
                    temp.next = newRight;;
                    newRight = newRight.next;
                    temp = temp.next;
                }
            }
            while (newLeft != null) {
                temp.next = newLeft;
                newLeft = newLeft.next;
                temp = temp.next;
            }
            while (newRight != null) {
                temp.next = newRight;;
                newRight = newRight.next;
                temp = temp.next;
            }
            return mergedLL.next;
        }

        ListNode mergeSort(ListNode head) {
            if (head == null || head.next == null) {
                return head;
            }

            ListNode middleListNode = findMiddleListNode(head);

            ListNode rightHead = middleListNode.next;
            middleListNode.next = null;

            ListNode newLeft = mergeSort(head);
            ListNode newRight = mergeSort(rightHead);

            return merge(newLeft, newRight);
        }

    }

    public static void main(String args[]) {
        LinkedList list = new LinkedList();
        list.addListNode(1);
        list.addListNode(2);
        list.addListNode(10);
        list.addListNode(45);
        list.addListNode(3);
        list.addListNode(9);
        list.addListNode(45);
        list.addListNode(100);
        list.addListNode(6);

        list.printLinkedList();

        list.head = list.mergeSort(list.head);

        list.printLinkedList();
    }
}
