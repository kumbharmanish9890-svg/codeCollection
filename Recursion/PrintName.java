class PrintName
{
	public static void printName(int n,int idx )
	{

		if(n == 0)
		{
			return;
		}

		idx ++;
		System.out.println(idx+". Manish Kumbhar");
		printName(n-1,idx ++);

	}

	public static void main(String args[])
	{

		printName(10,0);

	}
}