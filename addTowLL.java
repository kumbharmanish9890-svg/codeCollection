class addTowLL
{

	static class ListNode
	{
		ListNode next;
		int data ;

		ListNode(int data)
		{
			this.data = data;
			this.next = null;
		}
	}

	public ListNode addTowNumber(ListNode l1,ListNode l2)
	{

		int carry = 0;

		ListNode ansHead = new ListNode(-1);
		ListNode ansTail = ansHead;

		while(l1 != null || l2 != null || carry != 0)
		{
			int sum = 0;

			if(l1 != null)
			{
				sum = sum + l1.data;
				l1 = l1.next;
			}
			if(l2 != null)
			{
				sum = sum + l2.data;
				l2 = l2.next;
			}

			sum = sum + carry;

			int digit = sum % 10;

			ListNode newNode = new ListNode(digit);
			ansTail.next = newNode;
			ansTail = newNode;

			carry = sum/10;

		}

		ansHead = ansHead.next;

		return ansHead;

	}
	public static void main(String args[])
	{
		ListNode l1 = new ListNode(7);
		l1.next = new ListNode(4);
		l1.next.next = new ListNode(5);

		ListNode l2 = new ListNode(4);
		l2.next = new ListNode(2);
		l2.next.next = new ListNode(6);



		addTowLL obj = new addTowLL();
		ListNode result = obj.addTowNumber(l1, l2);

		ListNode temp = result;

		while(temp != null)
		{
			System.out.print(temp.data + "->");
			temp = temp.next;
		}

	}
}