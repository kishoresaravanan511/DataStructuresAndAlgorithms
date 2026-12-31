package recursion;

public class LinearSearch
{
    public static void main(String[] args)
    {
        System.out.println(isFound(new int[]{1,9,3,7,5,4},5,0));
    }
    private static boolean isFound(int[] arr,int target,int ind)
    {
        if(ind >= arr.length)
        {
            return false;
        }
        if(arr[ind] == target)
            return true;
        else {
            return isFound(arr,target,ind+1);
        }
    }
}












