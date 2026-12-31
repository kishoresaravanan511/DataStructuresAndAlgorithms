package recursion;

public class NonTailFactorial  //does not store the recursion stack.
{
    public static void main(String[] args)
    {
        System.out.println(fact(5,1));
    }
    private static int fact(int n,int x)
    {
        if(n<=1)
        {
            return x;
        }
        else {
            return fact(n-1,n*x);
        }
    }
}
