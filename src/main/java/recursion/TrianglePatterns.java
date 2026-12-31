package recursion;

public class TrianglePatterns
{
    public static void main(String[] args) {
        patterns2(4,0);
    }
    private static void patterns(int r,int c)
    {
        if(r == 0)
            return;

        if(c < r)
        {
            System.out.print("*");
            patterns(r,c+1);
        }
        else {
            System.out.println();
            patterns(r-1,0);
        }
    }
    private static void patterns2(int r,int c)
    {
        if(r == 0)
            return;

        if(c < r)
        {
            patterns2(r,c+1);
            System.out.print("*");
        }
        else {
            patterns2(r-1,0);
            System.out.println();
        }
    }
}

