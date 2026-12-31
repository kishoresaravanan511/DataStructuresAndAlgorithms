package recursion.Backtracking;

import java.util.*;
public class GenerateAllSubsets {
    public static void main(String[] args)
    {
        f(new int[] {1,2,3},0,new ArrayList<>());
    }
    static void f(int[] arr,int i , List<Integer> l)
    {
        if(i == arr.length)
        {
            System.out.print(l+" ");
            return;
        }
        else {
            l.add(arr[i]);
            f(arr,i+1,l);

            l.remove(l.size()-1);
            f(arr,i+1,l);
        }
    }
}
