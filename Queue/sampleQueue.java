import java.util.*;
class sampleQueue
{

	public static void main(String args[])
	{
		Deque<Integer> q = new ArrayDeque<>();

		q.offer(10);
		q.offer(30);
		q.offer(40);

		System.out.println(q.size());

		System.out.println(q);

		System.out.println(q.peek());

		System.out.println(q.poll());

		System.out.println(q.size());

		System.out.println(q.isEmpty());
	}
}