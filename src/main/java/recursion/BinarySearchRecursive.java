package recursion;

import java.util.*;
public class BinarySearchRecursive {
    public static void main(String[] args)
    {
        int[] arr = {1,2,3,5};
        System.out.println(f(arr,3,0,arr.length-1));
    }
    static int f(int[] arr,int target,int low,int high)
    {
        if(low > high)
        {
            return -1;
        }
        else {
            int mid = low+(high-low)/2;

            if(arr[mid] == target)
                return mid;
            else if(arr[mid] < target)
                return f(arr,target,mid+1,high);
            else
                return f(arr,target,low,mid-1);
        }
    }
}
