class oddEvenLL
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

	public ListNode OddEvenLL(ListNode head)
	{

		if(head == null)
		{
			return head;
		}
		if(head.next == null)
		{
			return head;
		}
		ListNode oddHead = head;
		ListNode oddTail = head;
		ListNode evenHead = head.next;
		ListNode evenTail = head.next;

		while(evenTail != null && evenTail.next != null)
		{

			oddTail.next = evenTail.next;
			oddTail = evenTail.next;

			evenTail.next = oddTail.next;
			evenTail = oddTail.next;
		}


		oddTail.next = evenHead;

		return oddHead;

	}


	public static void main(String args[])
	{

		ListNode head = new ListNode(30);
		head.next = new ListNode(40);
		head.next.next = new ListNode(68);
		head.next.next.next = new ListNode(78);
		head.next.next.next.next = new ListNode(45);
		head.next.next.next.next.next = new ListNode(90);

		ListNode temp = head;

		while(temp != null)
		{
			System.out.print(temp.val+ "->");
			temp = temp.next;
		}

		System.out.println();

		oddEvenLL obj = new oddEvenLL();


		head = obj.OddEvenLL(head);

		System.out.println("Odd Even Linked- List = ");
		ListNode temp1 = head;

		while(temp1 != null)
		{
			System.out.print(temp1.val+ "->");
			temp1 = temp1.next;
		}

		System.out.println();

	}
}
