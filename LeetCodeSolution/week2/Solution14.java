import java.util.PriorityQueue;
class Solution14 {
public ListNode mergeKLists(ListNode[] lists) {
         if (lists == null || lists.length == 0) return null;
         PriorityQueue<ListNode> pq = new PriorityQueue<>(
            (a, b) -> a.val - b.val
        );
        for (ListNode node : lists) {
            if (node != null) {
                pq.add(node);
            }
        }
         ListNode dummy = new ListNode(0);
        ListNode current = dummy;
         while (!pq.isEmpty()) {
            ListNode temp = pq.poll();
            current.next = temp;
            current = current.next;
            if (temp.next != null) {
                pq.add(temp.next);
            }
        }
         return dummy.next;
    }
}
