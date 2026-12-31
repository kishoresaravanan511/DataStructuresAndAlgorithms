package recursion;

public class RotatedBinarySearch
{
    public static void main(String[] args) {
        System.out.println(search(new int[]{5,6,7,1,2,3,4},3,0,6));
    }
    private static int search(int[] arr,int target,int left,int right)
    {
        if(left > right)    return -1;

        int mid = left + (right-left)/2;

        if(arr[mid] == target)  return mid;

        if(arr[left] <= arr[mid])  //left half is sorted
        {
            if(target >= arr[left] && target <= arr[mid])
            {
                return search(arr,target,left,mid-1);
            }
            else {
                return search(arr,target,mid+1,right);
            }
        }

        if(target >= arr[mid] && target <= arr[right])   //right space is sorted
        {
            return search(arr,target,mid+1,right);
        }

        return search(arr,target,left,mid-1);
    }
}

