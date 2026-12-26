class clinstairs
{
	public static int FindClinstairs(int n) //5
	{
		if(n == 1)
		{
			return 1;
		}
		if(n == 2)
		{
			return 2;
		}

		int ans = FindClinstairs(n-1) + FindClinstairs(n - 2); //4 + 3 = 7
		return ans;
	}

	public static void main(String args[])
	{

	 	int n = 3;
		System.out.println(FindClinstairs(n));

	}
}