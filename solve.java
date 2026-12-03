import java.util.*;
class solve
{
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {};
    }


	public static void main(String args[])
	{
		int[] arr = new int[5];

		Scanner sc = new Scanner(System.in);

		for(int i = 0 ;i<=arr.length;i++)
		{
			arr[i] = sc.nextInt();
		}
		int target = 10;

		solve obj = new solve();

		System.out.println(obj.towSum(arr,target));
	}
}