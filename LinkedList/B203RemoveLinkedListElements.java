package LinkedList;

class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

public class B203RemoveLinkedListElements {
    public static ListNode removeElements(ListNode head, int val) {
        // Tạo một nút giả để đơn giản hóa việc xử lý đầu danh sách
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode current = dummy;

        while (current.next != null) {
            if (current.next.val == val) {
                current.next = current.next.next; // Bỏ qua nút có giá trị cần xóa
            } else {
                current = current.next;
            }
        }
        return dummy.next;
    }
    // Phương thức để in danh sách liên kết
    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(6, new ListNode(3, new ListNode(4, new ListNode(5, new ListNode(6)))))));
        System.out.println("Original list:");
        printList(head);
        
        int val = 6;
        head = removeElements(head, val);
        System.out.println("List after removing " + val + ":");
        printList(head);
    }
}
