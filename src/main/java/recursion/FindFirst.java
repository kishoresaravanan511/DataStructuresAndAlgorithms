package recursion;

public class FindFirst
{
    public static void main(String[] args) {
        int[] arr = {9,2,3,6,2};
        System.out.println(f(arr,2,0));
    }
    static int f(int[] arr,int target,int i)
    {
        if(i == arr.length) return -1;
        if(arr[i] == target)    return i;
        else {
            return f(arr,target,i+1);
        }
    }
}
