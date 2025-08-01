import java.util.Scanner;

public class RotateCase1 {
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the number");
        int number = scn.nextInt();
        System.out.println("enter the rotation");
        int k = scn.nextInt();

        int temp = number;
        int count = 0;

        if(temp==0)
        {
            count = 0;
        }
        else
        {

        
            while(temp>0)
            {
                temp=temp/10;
                count++;
            }
        }
    
   int divisor = (int)Math.pow(10, k);
   int multiplier = (int)Math.pow(10, count-k);

    int q=number/divisor;  // 234/57   ---> 234 is q(quotent)
    int r=number%divisor;
    
    int NewNumber = (r*multiplier) + q;
    System.out.println("the new number is "+ NewNumber ); 

    }
    
}
