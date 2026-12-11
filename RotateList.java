class RotateList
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

	public ListNode rotateListKth(ListNode head,int k)
	{

		if(head == null || k == 0)
		{
			return head;
		}

		int len = 1;

		ListNode temp = head;

		while(temp.next != null)
		{
			len ++;
			temp = temp.next;
		}
		temp.next = head;

		k = k%len;

		temp = head;

		for(int i = 1;i<= len-k-1;i++)
		{
			temp = temp.next;
		}
		ListNode forward = temp.next;
		temp.next = null;

		return forward;


	}

	public static void main(String args[])
	{
		ListNode head = new ListNode(20);
		head.next = new ListNode(35);
		head.next.next = new ListNode(46);
		head.next.next.next = new ListNode(31);

		ListNode temp = head;

		while(temp != null)
		{
			System.out.print(temp.val +" - > ");
			temp=temp.next;
		}

		System.out.println();

		RotateList obj = new RotateList();

		head = obj.rotateListKth(head,1);

		ListNode t = head;

		while(t != null)
		{
			System.out.print(t.val + "->");
			t = t.next;
		}

		System.out.println();




	}
}