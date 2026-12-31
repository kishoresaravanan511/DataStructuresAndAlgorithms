package recursion;

public class ArrayPalindrome
{
    public static void main(String[] args) {
        int[] arr = {1,2,2,1};
        System.out.println(f(arr,0,arr.length-1));
    }
    static boolean f(int[] arr,int i,int j)
    {
        if(i >= j)  return true;

        if(arr[i] != arr[j])    return false;

        return f(arr,i+1,j-1);
    }
}
