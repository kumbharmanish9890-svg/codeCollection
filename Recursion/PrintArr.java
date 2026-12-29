class PrintArr
{
	static void printarr(int[] arr,int i)
	{
		if(i >= arr.length)
		{
			return;
		}

		System.out.println(arr[i]);

		printarr(arr,i+1);
	}
	public static void main(String args[])
	{
		int i = 0;
		int[] arr = {34,6,77,43,12,90};

		printarr(arr,i);

	}
}