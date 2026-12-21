import java.util.*;
class Fibonacci
{

	static public int fab(int n)
	{
		if(n == 0)
		{
			return 0;
		}
		if(n == 1)
		{
			return 1;
		}

		int ans = fab(n-1) + fab(n-2);

		return ans;
	}
	public static void main(String args[])
	{

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter n Number : = ");
		int n = sc.nextInt();

		System.out.println("answer : "+fab(n));
	}
}