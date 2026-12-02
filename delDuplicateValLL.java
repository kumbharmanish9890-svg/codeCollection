class delDuplicateValLL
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

	public ListNode delDuplicate(ListNode head)
	{
		if(head == null)
		{
			return head;
		}
		if(head.next == null)
		{
			return head;
		}

		ListNode prev = head;
		ListNode curr = head;

		while(curr != null)
		{
			if(prev.val != curr.val)
			{
				prev = prev.next;
				curr = curr.next;
			}else{

				prev.next = curr.next;
				curr = curr.next;
			}
		}
		return head;
	}



	public static void main(String args[])
	{

		ListNode head = new ListNode(10);
		head.next = new ListNode(10);
		head.next.next = new ListNode(20);
		head.next.next.next=new ListNode(30);
		head.next.next.next.next = new ListNode(40);
		head.next.next.next.next.next = new ListNode(40);

		ListNode temp = head;
		while(temp != null)
		{
			System.out.print(temp.val + "->");
			temp = temp.next;
		}
		System.out.println();

		delDuplicateValLL obj = new delDuplicateValLL();
		head = obj.delDuplicate(head);

		ListNode temp1 = head;

		while(temp1 != null)
		{
			System.out.print(temp1.val + "->");
			temp1 = temp1.next;
		}
		System.out.println();
	}
}