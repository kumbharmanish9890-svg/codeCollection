import java.util.*;

class insertBottom
{
    public static void helper(Stack<Integer> st, int value)
    {
        if (st.isEmpty())
        {
            st.push(value);
            return;
        }

        int tempVal = st.pop();

        helper(st, value);

        st.push(tempVal);
    }

    public static void insertBottom(Stack<Integer> st, int x)
    {
        helper(st, x);
    }

    public static void main(String[] args)
    {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(30);

        System.out.println("Before: " + st);



        insertBottom(st, 5);

        System.out.println("After : " + st);
    }
}