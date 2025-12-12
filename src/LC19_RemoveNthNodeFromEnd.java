class LC19_RemoveNthNodeFromEnd {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode current = head;
        int cnt = 0;

        while(current != null) {
            current = current.next;
            cnt++;
        }

        if(n == cnt) {
            return head.next;
        }

        int index = cnt - n - 1;
        cnt = 0;
        current = head;

        while(cnt < index) {
            current = current.next;
            cnt++;
        }

        current.next = current.next.next;
        return head;
    }
}