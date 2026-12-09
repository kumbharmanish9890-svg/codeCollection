import java.util.*;
class powerOf
{

	public static int powerOfNum(int n)
	{

		if(n == 0)
		{
			return 1;
		}

		return n * powerOfNum(n-1);
	}
	public static void main(String args[])
	{

		powerOf obj = new powerOf();

		Scanner sc = new Scanner(System.in);


		System.out.print("Enter Power Number = ");
		int num = sc.nextInt();

		System.out.println(obj.powerOfNum(num));
	}
}