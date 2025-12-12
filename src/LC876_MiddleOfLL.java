class LC876_MiddleOfLL {
    public ListNode middleNode(ListNode head) {
        ListNode curr = head;
        int size = 0;

        while(curr != null) {
            curr = curr.next;
            size++;
        }

        int cnt = 0, mid = size / 2;
        curr = head;

        while(cnt < mid) {
            curr = curr.next;
            cnt++;
        }

        return curr;
    }
}