class SumOfLLAddOne
{

	static class ListNode
	{

		ListNode next;
		int val;
		ListNode(int val)
		{
			this.val = val;
			this.next = null;
		}
	}
	public ListNode reverseLL(ListNode head)
	{
		ListNode currNode = head;
		ListNode prevNode = null;


		while(currNode != null)
		{
			ListNode forwad = currNode.next;

			currNode.next = prevNode;
			prevNode = currNode;
			currNode = forwad;
		}
		return prevNode;
	}

	public ListNode PlusOne(ListNode head)
	{
		head = reverseLL(head);

		ListNode curr = head;
		int carry = 1;

		while(curr != null)
		{
			int nodeVal = curr.val;
			int sum = nodeVal + carry;
			int digit = sum%10;
			curr.val = digit;

			carry = sum / 10;

			if(curr.next == null && carry > 0)
			{
				curr.next = new ListNode(carry);
				carry = 0;
			}
			curr = curr.next;
		}

		head = reverseLL(head);

		return head;
	}
	public static void main(String args[])
	{

		ListNode head = new ListNode(9);
		head.next = new ListNode(9);
		head.next.next = new ListNode(9);

		SumOfLLAddOne obj = new SumOfLLAddOne();
		head = obj.PlusOne(head);

		ListNode temp = head;

		while(temp != null)
		{
			System.out.print( temp.val + "->");
			temp = temp.next;
		}

		System.out.println();

	}
}