import java.util.*;
class stackAllOperations
{
	static class myStack
	{

		private int[] arr;
		private int capacity;
		private int top;


		public myStack(int capacity)
		{
			this.capacity = capacity;
			this.arr = new int[capacity];
			this.top = -1;

		}


		public void push(int val)
		{

			if(top == capacity-1)
			{
				System.out.println("cant insert Element .Stack is overflow");
				return;
			}
			else
			{
				top++;
				arr[top] = val;
			}
		}
		public void pop()
		{
			if(top == -1)
			{
				System.out.println("cant pop ,Stack is underflow");
				return;
			}else{

				arr[top] = -1;
				top--;
			}

		}
		public int peek()
		{
			if(top == -1)
			{
				System.out.println("There is No element");
				return -1;
			}else{

				return arr[top];
			}
		}
		public int getSize()
		{
			return top +1;
		}
		public boolean checkIsEmpty()
		{
			if(top == -1)
			{
				return true;
			}else{
				return false;
			}
		}
		public int getCapacity()
		{

			return this.capacity;
		}
	}


	public static void printStack(myStack st)
	{

		while(!st.checkIsEmpty())
		{

			System.out.println(st.peek());
			st.pop();
		}
	}
	public static void main(String args[])
	{

		myStack st = new myStack(3);
		st.push(50);
		st.push(40);
		st.push(78);
		//st.push(79);


		//st.pop();
		//System.out.println(st.getSize());
		//System.out.println(st.peek());

		//System.out.println(st.getCapacity());

		//st.pop();
		//st.pop();
		//st.pop();

		//System.out.println(st.checkIsEmpty());

		System.out.println("stack Elements");

		printStack(st);


	}
}