class MajorityEle
{

	private int findMajority(int[] a)
	{
		int count = 0,major = 0;

		for(int i = 0;i<a.length;i++)
		{
			if(count == 0)
			{
				major = a[i];
				count = 1;
			}else if (a[i] == major){
				count ++;
			}else{

				count --;
			}
		}
		return major;

	}

	private boolean isMajority(int[] a,int majNum)
	{
		int count = 0,size = a.length;


		for(int i = 0;i < size; i++)
		{
			if(a[i] == majNum)
			{

				count ++;
			}
		}
		return (count > size / 2) ? true : false;
	}
	private void printMajority(int[] a)
	{

		int majorityNum = findMajority(a);

		System.out.println(isMajority(a,majorityNum) ?
					majorityNum : "None");
	}
	public static void main(String args[])
	{
		int[] a ={3,3,4,2,4,4,2,4,4};
		MajorityEle m = new MajorityEle();
		m.printMajority(a);


	}
}