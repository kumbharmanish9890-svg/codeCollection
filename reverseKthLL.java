class reverseKthLL
{
	static class ListNode
	{

		ListNode next;
		int data;

		ListNode(int data)
		{
			this.data = data;
			this.next = null;
		}
	}
	public ListNode reverseKGroup(ListNode head,int k)
	{
		int len = 0;
		ListNode temp = head;

		while(temp != null)
		{
			len++;
			temp = temp.next;
		}

		if(len < k)
		{
			return head;
		}

		ListNode prev = null;
		ListNode curr = head;

		 for(int i = 1;i<=k;i++)
		 {
				 ListNode forward = curr.next;
				 curr.next = prev;
				 prev = curr;
				 curr = forward;
		 }

		 ListNode recursionKAns = reverseKGroup(curr,k);

		 head.next = recursionKAns;
		 return prev;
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
		head.next.next.next.next.next.next.next.next = new ListNode(9);
		head.next.next.next.next.next.next.next.next.next = new ListNode(10);

		reverseKthLL obj = new reverseKthLL();
		head = obj.reverseKGroup(head,3);

		ListNode temp = head;

		while(temp != null)
		{
			System.out.print(temp.data + "->");
			temp = temp.next;
		}

		System.out.println();



	}
}