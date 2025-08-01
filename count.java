import java.util.*;
public class count {
    public static void main (String[] args){
        
        Scanner scn = new Scanner(System.in);
        int number = scn.nextInt();

        int temp = Math.abs(number);
        int count = 0;

        if(temp == 0)
        {
            System.out.println(number + " has 1 digit ");
        }
        else
        {
            while(temp>0)
            {
            temp = temp/10;
            count ++;
            }
        
        System.out.println("the number of digit in " + number + " are " +count );
        }

        scn.close();
    }
    
}
