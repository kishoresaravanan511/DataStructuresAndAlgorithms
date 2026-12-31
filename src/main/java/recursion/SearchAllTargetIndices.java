package recursion;

import java.util.ArrayList;

public class SearchAllTargetIndices
{
    public static void main(String[] args) {
        System.out.println(findAllIndex2(new int[]{1,3,5,2,2,7,5},2,0));
    }
//    private static ArrayList<Integer> findAllIndex(int[] arr, int target,int ind ,ArrayList<Integer> ans) {
//        if (arr.length == ind)
//        {
//            return ans;
//        }
//        if(arr[ind] == target)
//        {
//            ans.add(ind);
//        }
//        return findAllIndex(arr,target,ind+1,ans);
//    }
private static ArrayList<Integer> findAllIndex2(int[] arr, int target,int ind) {
    ArrayList<Integer> ans = new ArrayList<>();

    if (arr.length == ind)
    {
        return ans;
    }
    if(arr[ind] == target)
    {
        ans.add(ind);
    }
    ArrayList<Integer> res = findAllIndex2(arr,target,ind+1);
    ans.addAll(res);
    return ans;
}
}

