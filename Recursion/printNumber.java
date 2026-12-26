class printNumber
{
	 static void PrintNum(int n)
	{
		if(n >= 11)
		{
			return;
		}

		System.out.println(n);
		PrintNum(n+1);

	}
	public static void main(String args[])
	{

		PrintNum(1);

	}
}