class Node
{
	int data;
	Node next;
	Node(int data)
	{
		this.data = data;
		this.next = null;
	}
}

class skipMDelNLL
{

	public  Node LinkDelete(int m,int n,Node head)
	{

		Node prev = null;
		Node curr = head;

		while(curr !=null)
		{
			for(int i = 1;i<=m && curr != null;i++)
			{

				prev = curr;
				curr = curr.next;
			}
			if(curr == null)
			{
				return head;
			}
			for(int i = 1;i<=n && curr != null;i++)
			{
				curr = curr.next;
			}
			prev.next = curr;
		}
		return head;
	}

	public static void main(String args[])
	{

		Node head = new Node(24);
		head.next = new Node(10);
		head.next.next = new Node(30);
		head.next.next.next = new Node(40);
		head.next.next.next.next = new Node(50);
		head.next.next.next.next.next = new Node(100);
		head.next.next.next.next.next.next = new Node(78);

		Node temp =  head;

		while(temp != null)
		{
			System.out.print(temp.data + "->");
			temp = temp.next;
		}


		System.out.println();

		skipMDelNLL obj = new skipMDelNLL();
		head = obj.LinkDelete(3,2,head);

		Node t = head;
		while(t != null)
		{
			System.out.print(t.data + "->");
			t = t.next;
		}

		System.out.println();


	}
}