package recursion;

public class ArrayElements {
    public static void main(String[] args)
    {
        int[] arr = {1,0,9,2,3};
        f(arr,0);
    }
    static void f(int[] arr,int i){
        if(i>=arr.length)
        {
            return;
        }
        else {
            System.out.print(arr[i]+" ");
            f(arr,i+1);
        }
    }
}
