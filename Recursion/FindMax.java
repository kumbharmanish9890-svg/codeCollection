class FindMax
{
	static void findMax(int arr[],int i,int maxi)
	{

		if(i >= arr.length)
		{
			System.out.println("Max Value= " + maxi);
			return;
		}
		if(arr[i] > maxi)
		{
			maxi = arr[i];
		}

		findMax(arr,i+1,maxi);
	}

	public static void main(String args[])
	{
		int arr[] = {87,43,67,88,99,54,32};
		int i = 0;
		int maxi = Integer.MIN_VALUE;

		findMax(arr,i,maxi);


	}
}