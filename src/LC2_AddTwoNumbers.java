public class LC2_AddTwoNumbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummyNode = new ListNode(-1);
        ListNode l3 = dummyNode;
        int carryForward = 0;
        int sum = 0;
        while(l1 != null || l2 != null){

            sum = carryForward;

            if(l1 != null) sum += l1.val;
            if(l2 != null) sum += l2.val;

            carryForward = sum / 10;
            ListNode newNode = new ListNode(sum % 10);
            l3.next = newNode;
            l3 = l3.next;

            if(l1 != null) l1 = l1.next;
            if(l2 != null) l2 = l2.next;
        }

        if(carryForward > 0) {
            ListNode newNode = new ListNode(carryForward);
            l3.next = newNode;
        }
        return dummyNode.next;
    }
}
