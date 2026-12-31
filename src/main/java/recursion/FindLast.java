package recursion;

public class FindLast
{
    public static void main(String[] args)
    {
        int[] arr = {1,2,2,1,3,4,5};
        System.out.println(f(arr,2,0));
    }
    static int f(int[] arr,int target,int i) {

        if(i == arr.length)
        {
            return -1;
        }

        int ans = f(arr,target,i+1);

        if(ans != -1)
        {
            return ans;
        }

        if(arr[i] == target)
        {
            return i;
        }
        return -1;
    }
}
