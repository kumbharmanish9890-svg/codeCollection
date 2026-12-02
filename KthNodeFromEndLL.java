class KthNodeFromEndLL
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

	public int KthNodeFromEnd(ListNode head,int k)
	{

		ListNode prev = head;
		ListNode curr = head;


		for(int i = 1;i<=k;i++)
		{
			curr = curr.next;
		}

		while(curr != null)
		{
			curr = curr.next;
			prev = prev.next;
		}

		int value = prev.val;
		return value;
	}

	public static void main(String args[])
	{

		ListNode head = new ListNode(20);
		head.next = new ListNode(10);
		head.next.next = new ListNode(30);
		head.next.next.next = new ListNode(40);
		head.next.next.next.next = new ListNode(50);
		head.next.next.next.next.next = new ListNode(100);


		ListNode temp = head;

		while(temp != null)
		{
			System.out.print(temp.val + "->");
			temp = temp.next;
		}
		System.out.println();

		KthNodeFromEndLL obj = new KthNodeFromEndLL();

		System.out.println(obj.KthNodeFromEnd(head,3));

	}
}
