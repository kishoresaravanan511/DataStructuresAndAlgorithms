package recursion;

public class CountOccurenceOfTarget
{
    public static void main(String[] args)
    {
        int[] arr = {1,8,1,9,5,1};
        System.out.println(f(arr,1,0));
    }
    static int f(int[] arr , int target,int i)
    {
        if(i == arr.length)
        {
            return 0;
        }
        if(arr[i] == target)
        {
            return 1+f(arr,target,i+1);
        }
        else {
            return 0+f(arr,target,i-1);
        }
    }
}
