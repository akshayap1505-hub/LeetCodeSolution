class Solution16 {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        int count = 0;
        while (temp != null && count < k) {
            temp = temp.next;
            count++;
        }
        if (count < k) return head;
        ListNode prev = null;
        ListNode current = head;
        ListNode nextNode = null;
        count = 0;
        
        while (current != null && count < k) {
            nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
            count++;
        }
        if (nextNode != null) {
            head.next = reverseKGroup(nextNode, k);
        }
        
        return prev;
    }
}