
// Linked List
// find & Remove Nth Node from the end
class Main {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head.next == null) {
            return null;
        }
        int size = 0;
        ListNode temp = head;
        while (temp != null) {
            temp = temp.next;
            size++;
        }
        if (n == size) {
            return head.next;
        }
        int ptf = size - n; //position to find
        ListNode prev = head;
        int cp = 1; //current position

        while (cp != ptf) {
            prev = prev.next;
            cp++;
        }
        prev.next = prev.next.next;
        return head;
    }

    //Palindrome Linked List
    public ListNode getMiddle(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        whlie(fast.next != null && fast.next.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) {
            return true;
        }
        ListNode firstHalfEnd = getMiddle(head);
        ListNode secondHalfStart = reverse(firstHalfEnd.next);
        ListNode firstHalStart = head;

        while (secondHalfStart != null) {
            if (secondHalfStart.val != firstHalStart.val) {
                return false;
            }
            secondHalfStart = secondHalfStart.next;
            firstHalStart = firstHalStart.next;
        }
        return true;
    }

    // Floyd's Algorithm
    //Detecting llop in a Linked List
    public boolean hascycle(ListNode head) {
        if(head == null){
            return false;
        }
        Listnode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (fast == slow) {
                return true;
            }
        }
        return false;
    }
}
        