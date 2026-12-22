import java.util.*;
class AddNNumber
{
	public static int sumNum(int n)
	{
		int ans =0;

		if(n==0)
		{
			return;
		}
		if(n==1)
		{
			return ;
		}

		 ans = n + sumNum(n-1);
		return ans;
	}
	public static void main(String args[])
	{

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter n Number : ");
		int n = sc.nextInt();

		System.out.println("Ans = " + sumNum(n));
	}
}