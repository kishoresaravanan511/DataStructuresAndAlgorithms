package recursion;

public class CountZerosInANumber
{
    public static void main(String[] args) {
        System.out.println(f(102020204,0));
    }
    static int f(int num,int c)
    {
        if(num == 0)
        {
            return c;
        }
        else {
            int d = num%10;
            if(d == 0)
            {
               return f(num/10,c+1);
            }
            else {
                return f(num/10,c);
            }
        }
    }
}
