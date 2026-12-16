class LinkedListInCycle
{
	static class ListNode
	{
		int data;
		ListNode next;

		ListNode(int data)
		{
			this.data = data;
			this.next = null;
		}

	}
	public ListNode detectCycle(ListNode head)
	{

		ListNode slow = head;
		ListNode fast = head;
		boolean hasCycle = false;

		while(fast != null)
		{
			fast = fast.next;
			if(fast != null)
			{
				fast = fast.next;
				slow = slow.next;
			}
			if(fast == slow)
			{
				hasCycle = true;
				break;
			}
		}
		if(hasCycle == false)
		{
			return null;
		}

		slow = head;
		while(fast != slow)
		{
			slow = slow.next;
			fast = fast.next;
		}
		ListNode startNode = slow;
		return startNode;
	}
	public static void main(String args[])
	{
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(6);
        head.next.next.next.next.next.next = new ListNode(7);
        head.next.next.next.next.next.next.next = new ListNode(8);


        // Create Cycle: 5 -> 3
          head.next.next.next.next.next.next.next = head.next.next.next.next;

        LinkedListInCycle obj = new LinkedListInCycle();

        ListNode result = obj.detectCycle(head);

        if (result != null)
        {
            System.out.println("Cycle detected!");
            System.out.println("Cycle starting node: " + result.data);
        } else
        {
            System.out.println("Cycle not detected!");
        }


	}
}