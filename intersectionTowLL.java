class intersectionTowLL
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

	public ListNode getInterSectionNode(ListNode headA,ListNode headB)
	{

		if(headA == null && headB == null)
		{
			return null;
		}

		ListNode a = headA;
		ListNode b = headB;

		while(a != null && b != null)
		{
			a = a.next;
			b = b.next;
		}
		if(a == null)
		{
			int BExtraLen = 0;
			while(b != null)
			{
				BExtraLen++;
				b = b.next;
			}
			while(BExtraLen-->0)
			{
				headB = headB.next;
			}
		}
		else
		{
			int AExtraLen = 0;
			while(a != null)
			{
				AExtraLen++;
				a = a.next;
			}
			while(AExtraLen-->0)
			{
				headA = headA.next;
			}

		}
		while(headA != null && headB != null)
		{
			if(headA == headB)
			{
				return headA;
			}else{

				headA = headA.next;
				headB = headB.next;
			}
		}
		return null;

	}

	public static void main(String args[])
	{
		ListNode common = new ListNode(5);
		common.next = new ListNode(15);


		ListNode headA = new ListNode(10);
		headA.next = new ListNode(30);
		headA.next.next = new ListNode(40);
		headA.next.next.next = common;


		ListNode headB = new ListNode(50);
		//headB.next = new ListNode(60);
		headB.next = common;

		intersectionTowLL obj = new intersectionTowLL();
		ListNode rs = obj.getInterSectionNode(headA,headB);

		if(rs != null)
		{
			System.out.println("Intersection  at Node value " + rs.val);
		}else{
			System.out.println("No Intersection ");

		}

	}
}