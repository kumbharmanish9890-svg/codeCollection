import java.util.*;
class printMidEleSt
{

	public static void printMidEleFromSt(Deque<Integer> st , int size,int count)
	{


		if(count == size/2)
		{
			int midEle = st.peek();
			System.out.println("Middel Element in Stack " + midEle);
			return;
		}

		st.pop();
		count ++;

		printMidEleFromSt(st,size,count);
	}

	public static void main(String args[])
	{

		Deque<Integer> st = new ArrayDeque<>();

		st.push(20);
		st.push(45);
		st.push(66);
		st.push(88);
		st.push(90);
		st.push(9);
		st.push(78);

		int count = 0;
		int size = st.size();

		printMidEleFromSt(st,size,count);

	}
}