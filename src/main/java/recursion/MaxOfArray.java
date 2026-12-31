package recursion;

public class MaxOfArray
{
    public static void main(String[] args)
    {
         int[] arr = {9,1,-8,1,3,-705};
         System.out.println(f(arr,Integer.MIN_VALUE,0));
    }
    static int f(int[] arr,int max,int i)
    {
        if(i == arr.length)
        {
            return max;
        }
        else {
            return f(arr,Math.max(max,arr[i]),i+1);
        }
    }
}
