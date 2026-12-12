class sortZOTLL
{
	static class Node
	{
		Node next;
		int val;
		Node(int val)
		{
			this.val = val;
			this.next = null;
		}
	}

	public Node sortList(Node head)
	{
		Node zeroHead = new Node(-1);
		Node zeroTail = zeroHead;

		Node oneHead = new Node(-1);
		Node  oneTail= oneHead;

		Node towHead = new Node(-1);
		Node towTail = towHead;


		Node temp = head;
		while(temp != null)
		{

			if(temp.val == 0)
			{
				Node nodeToInsert = temp;
				temp = temp.next;
				zeroTail.next = nodeToInsert;
				zeroTail = nodeToInsert;

			}else if(temp.val == 1)
			{
				Node nodeToInsert = temp;
				temp = temp.next;
				oneTail.next = nodeToInsert;
				oneTail = nodeToInsert;
			}else if(temp.val == 2)
			{
				Node nodeToInsert = temp;
				temp = temp.next;
				towTail.next = nodeToInsert;
				towTail = nodeToInsert;
			}
		}

	//	zeroTail.next = (oneHead.next != null)? oneHead.next: towHead.next;

		zeroHead = zeroHead.next;

		if(oneHead.next != null)
		{
		    zeroTail.next = oneHead.next;   // zero ? one
		    oneTail.next = towHead.next;    // one ? two  (?? ?????? ????)
		}
		else
		{
		    zeroTail.next = towHead.next;   // one ??????: zero ? two
		}

		towTail.next = null;

		return zeroHead;



	}

	public static void main(String args[])
	{

		Node head = new Node(0);
		head.next = new Node(1);
		head.next.next = new Node(0);
		head.next.next.next = new Node(2);
		head.next.next.next.next = new Node(2);
		head.next.next.next.next.next = new Node(2);
		head.next.next.next.next.next.next = new Node(0);
		head.next.next.next.next.next.next.next = new Node(1);
		head.next.next.next.next.next.next.next.next = new Node(2);

		Node temp = head;

		while(temp != null)
		{
			System.out.print(temp.val + " -> ");
			temp = temp.next;
		}

		System.out.println();

		sortZOTLL obj = new sortZOTLL();
		head = obj.sortList(head);
		Node temp1 = head;

		while(temp1 != null)
		{
			System.out.print(temp1.val + " -> ");
			temp1 = temp1.next;
		}

		System.out.println();



	}
}