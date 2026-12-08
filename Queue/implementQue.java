class implementQue
{

	 static class myQueue
	 {
	 	int[] arr;
	 	int front;
	 	int rear;
	 	int size;
	 	int capacity;


	 	public myQueue(int n)
		{

			 arr = new int[n];
			 capacity = n;
			 size = 0;
			 front = 0;
			 rear = -1;
		}


		public boolean enqueue(int val)
		{
			if(isFull())
			{
				return false;
			}else{
				rear++;
				arr[rear] = val;
				size++;
				return true;
			}

		}
		public int dequeue()
		{
			if(isEmpty())
			{
				return -1;
			}
			else
			{
				int removeval = arr[front];
				arr[front] = -1;
				front ++;
				size--;
				return removeval;
			}
		}
		public int getFront()
		{
			if(isEmpty())
			{
				return -1;
			}
			else
			{
				return arr[front];
			}
		}
		public int getRear()
		{
			if(isEmpty())
			{
				return -1;
			}
			else
			{
				return arr[rear];
			}
		}
		public boolean isEmpty()
		{
			if(size == 0)
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		public boolean isFull()
		{
			if(rear==capacity -1)
			{
				return true;
			}else{

				return false;
			}

		}
	}
	public static void main(String args[])
	{
		myQueue q = new myQueue(5);


		System.out.println(q.enqueue(30));

	}
}