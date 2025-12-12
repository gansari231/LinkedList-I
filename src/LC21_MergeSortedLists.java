class LC21_MergeSortedLists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode list3 = new ListNode(-1);
        ListNode head3 = list3;

        while(list1 != null && list2 != null) {
            if(list1.val <= list2.val) {
                head3.next = list1;
                list1 = list1.next;
            }
            else {
                head3.next = list2;
                list2 = list2.next;
            }
            head3 = head3.next;
        }

        if (list1 != null) {
            head3.next = list1;
        } else if (list2 != null) {
            head3.next = list2;
        }

        return list3.next;
    }
}