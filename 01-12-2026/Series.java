/*Write a java program to print the series:X,X^2,X^3,....,X^n */
import java.util.Scanner;
class Series
{
    int x, n;
    Series()
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        x = sc.nextInt();

        System.out.print("Enter n: ");
        n = sc.nextInt();
    }

    void display()
    {
        int p = 1;

        for(int i = 1; i <= n; i++)
        {
            p = p * x;
            System.out.print(p);
            if(i<n)
            {
                System.out.print(" , ");
            }
        }
    }

    public static void main(String args[])
    {
        Series obj = new Series();
        obj.display();
    }
}