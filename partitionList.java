class partitionList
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
	public ListNode partition(ListNode head,int x)
	{

		if(head == null)
		{
			return head;
		}

		ListNode lessHead = new ListNode(-1);
		ListNode lessTail = lessHead;
		ListNode greHead = new ListNode(-1);
		ListNode greTail = greHead;

		ListNode temp = head;

		while(temp != null)
		{
			if(temp.data >= x)
			{
				greTail.next = temp;
				greTail = greTail.next;
			}else{

				lessTail.next = temp;
				lessTail = lessTail.next;
			}

			temp = temp.next;
		}


		lessTail.next = greHead.next;
		lessHead = lessHead.next;

		return lessHead;

	}
	public static void main(String[] args)
	{


		ListNode head = new ListNode(1);
		head.next = new ListNode(4);
		head.next.next = new ListNode(2);
		head.next.next.next = new ListNode(3);
		head.next.next.next.next = new ListNode(2);
		head.next.next.next.next.next = new ListNode(5);

		partitionList obj = new partitionList();
		head  = obj.partition(head,3);

		ListNode temp = head;

		while(temp != null)
		{
			System.out.print(temp.data + " -> ");
			temp = temp.next;
		}
		System.out.println();


	}
}