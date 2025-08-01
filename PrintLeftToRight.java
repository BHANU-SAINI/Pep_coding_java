import java.util.*;
public class PrintLeftToRight {

    public static void main(String[] args) {
        
    
    
    Scanner scn = new Scanner(System.in);
        int number = scn.nextInt();

        int temp = Math.abs(number);
        int count = 0;

        if(temp == 0)
        {
            count = count + 1;
        }
        else
        {
            while(temp>0)
            {
            temp = temp/10;
            count ++;
            }
        
        }
       int div =(int) Math.pow(10,count - 1);

       while(div != 0)
       {
                int  digit = number/div;
                System.out.println(digit);

                number = number%div;
                div = div/10;
       }

       scn.close();
    }
 }
