package recursion;

public class SumOfArray
{
    public static void main(String[] args) {
        int[] arr = {3,2,5,5};
        System.out.println(f(arr,0,0));
    }
    static int f(int[] arr,int sum,int i)
    {
        if(i >= arr.length)
        {
            return sum;
        }
        else
        {
            return sum + f(arr,arr[i],i+1);
        }
    }
}
