import java.util.*;
class BinaryTree
{

	static class Node
	{
		int val;
		Node right;
		Node left;

		Node(int val)
		{
			this.val = val;
			this.right = null;
			this.left = null;
		}
	}
	static Node BuildTree()
	{

		Scanner sc = new Scanner(System.in);

		int val;

		System.out.print("Enter the Data : ");
		val = sc.nextInt();

		Node root = new Node(val);

		if(val == -1)
		{
			return null;
		}

		System.out.println("Insert data in Left" + val);
		root.left = BuildTree();

		System.out.println("Insert Data in Right" + val);
		root.right = BuildTree();

		return root;
	}

	public static void main(String args[])
	{

		Node root = BuildTree();
		System.out.println("Create tree Successfully!");
	}
}