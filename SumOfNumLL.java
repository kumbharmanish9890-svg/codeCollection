// time Complexity = O(n);
//space  Complexity = O(n);
class SumOfNumLL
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

	public ListNode mergeSumOfNum(ListNode head)
	{

		ListNode ansHead = null;
		ListNode ansTail = null;
		int sum = 0;

		ListNode t = head.next;
		while(t != null)
		{

			if(t.val == 0)
			{
				ListNode node = new ListNode(sum);
				if(ansHead == null)
				{
					ansHead = node;
					ansTail = node;
				}else{
					ansTail.next = node;
					ansTail = node;
				}
				sum = 0;
			}else{

				sum = sum + t.val;
			}
			t = t.next;

		}
		return ansHead;
	}
	public static void main(String args[])
	{

		ListNode head = new ListNode(0);
		head.next = new ListNode(3);
		head.next.next = new ListNode(2);
		head.next.next.next = new ListNode(0);
		head.next.next.next.next= new ListNode(5);
		head.next.next.next.next.next = new ListNode(7);
		head.next.next.next.next.next.next = new ListNode(0);

		ListNode temp = head;

		while(temp != null)
		{

			System.out.print(temp.val + "->");
			temp = temp.next;
		}
		System.out.println();

		SumOfNumLL obj = new SumOfNumLL();
		head =  obj.mergeSumOfNum(head);

		ListNode temp1 = head;

		while(temp1 != null)
		{

			System.out.print(temp1.val + "->");
			temp1 = temp1.next;
		}
		System.out.println();

	}

}