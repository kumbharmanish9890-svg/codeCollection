class splitLL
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
	public ListNode[] splitListToParts(ListNode head,int k)
	{
		ListNode[] ans = new ListNode[k];
		ListNode temp = head;

		int len = 0;

		while(temp != null)
		{
			len ++;
			temp = temp.next;
		}

		int baseSize = (len/k);
		int extranode = (len%k);

		ListNode prev = null;
		ListNode curr = head;

		for(int part=0;part<k;part++)
		{
			if(curr == null)
			{
				ans[part] = curr;
				continue;
			}

			ans[part] = curr;

			int width = baseSize + (extranode > 0?1:0);

			extranode--;

			for(int i = 1;i<=width;i++)
			{
				prev = curr;
				curr = curr.next;
			}
			prev.next = null;
			prev = null;
		}
		return ans;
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


		splitLL obj = new splitLL();

		//head = obj.splitListToParts(head,3);

		ListNode[] parts = obj.splitListToParts(head, 3);

		for (int i = 0; i < parts.length; i++)
		{
		    System.out.print("Part " + (i + 1) + ": ");

		    ListNode temp = parts[i];
		    while (temp != null)
		    {
		        System.out.print(temp.data + "->");
		        temp = temp.next;
		    }

		    System.out.println("null");
		}
	}
}