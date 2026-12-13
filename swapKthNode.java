class swapKthNode
{
	static class ListNode
	{
		int data;
		ListNode next;

		ListNode(int data)
		{
			this.next= null;
			this.data = data;
		}
	}
	public ListNode swapNode(int k,ListNode head)
	{
		ListNode frist = head;
		for(int i = 1 ;i<=(k-1);i++)
		{
			frist = frist.next;
		}

		ListNode temp = frist.next;
		ListNode second = head;

		while(temp != null)
		{
			temp = temp.next;
			second = second.next;
		}

		int tempVal = frist.data;
		frist.data = second.data;
		second.data = tempVal;

		return head;
	}

	public static void main(String args[])
	{

		ListNode head = new ListNode(24);
		head.next = new ListNode(10);
		head.next.next = new ListNode(30);
		head.next.next.next = new ListNode(40);
		head.next.next.next.next = new ListNode(50);
		head.next.next.next.next.next = new ListNode(100);
		head.next.next.next.next.next.next = new ListNode(78);


		ListNode temp =  head;

		while(temp != null)
		{
			System.out.print(temp.data + "->");
			temp = temp.next;
		}

		System.out.println();

		swapKthNode obj = new swapKthNode();
		head = obj.swapNode(3,head);

		ListNode temp1 =  head;

		while(temp1 != null)
		{
			System.out.print(temp1.data + "->");
			temp1 = temp1.next;
		}

		System.out.println();




	}
}