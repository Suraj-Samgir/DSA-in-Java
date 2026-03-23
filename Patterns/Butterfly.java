import java.util.Scanner;

public class Butterfly
{
    public static void printEvenUpperHalf(int width)
    {
        for(int i=0; i<width/2; i++)
        {
            for(int j=0; j<width; j++)
            {
                if(j<=i || j>=(width-i-1))
                    System.out.print(" * ");
                else
                    System.out.print("   ");
            }
            System.out.println();
        }
    }

    public static void printOddUpperHalf(int width)
    {
        for(int i=0; i<=width/2; i++)
        {
            for(int j=0; j<width; j++)
            {
                if(j<=i || j>=(width-i-1))
                    System.out.print(" * ");
                else
                    System.out.print("   ");
            }
            System.out.println();
        }
    }

    public static void printEvenLowerHalf(int width)
    {
        for(int i=0; i <= width/2; i++)
        {
            for(int j=0; j<width; j++)
            {
                if((j < (width/2)-i) || (j >= (width/2)+i))
                {
                    System.out.print(" * ");
                }else{
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }

    public static void printOddLowerHalf(int width)
    {
        for(int i=0; i <= width/2; i++)
        {
            for(int j=0; j<width; j++)
            {
                if((j <= (width/2)-i) || (j >= (width/2)+i))
                {
                    System.out.print(" * ");
                }else{
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Width of Butterfly : ");
        int width = sc.nextInt();

        if(width%2 == 0)
        {
            printEvenUpperHalf(width);
            printEvenLowerHalf(width);
        }else {
            printOddUpperHalf(width);
            printOddLowerHalf(width);
        }

    }
}