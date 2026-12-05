class sumOfLL
{

	static class ListNode
	{

		int val;
		ListNode next;

		ListNode(int val)
		{
			this.val = val;
			this.next = null;
		}
	}

	public ListNode sumOfEle(ListNode head)
	{

		ListNode read = head.next;
		ListNode write = head;

		while(read != null)
		{
			int sum = 0;

			while(read.val != 0)
			{
				sum = sum +read.val;
				read = read.next;
			}

			write.val = sum;

			write.next = read.next;
			read = read.next;
			write = write.next;
		}

		return head;

	}

	public static void main(String args[])
	{

		ListNode head = new ListNode(0);
		head.next = new ListNode(56);
		head.next.next = new ListNode(6);
		head.next.next.next = new ListNode(0);
		head.next.next.next.next = new ListNode(90);
		head.next.next.next.next.next = new ListNode(67);
		head.next.next.next.next.next.next = new ListNode(0);



		ListNode temp = head;
		while(temp != null)
		{

			System.out.print(temp.val + "->");
			temp = temp.next;
		}

		System.out.println();

		sumOfLL obj = new sumOfLL();
		head = obj.sumOfEle(head);

		ListNode t = head;

		while(t != null)
		{
			System.out.print(t.val + "->");
			t = t.next;
		}

		System.out.println();



	}
}