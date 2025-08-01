// pepcoding inverser question it has special conditions------  THOUGH
import java.util.Scanner;

public class InversePepcoding {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int number = scn.nextInt();
        int count = 0;
        int p;


        // counting digit 
                    int temp = number;
                    if(temp == 0)
                    {
                        count = 1;
                        System.out.println("invalid as it has 0 ");  
                    }
                    else
                    {
                        while(temp > 0)
                        {
                            temp = temp/10;
                            count = count + 1;
                        }
                    }
        
        int[] inverse = new int[count];

        for(int i = 1; i <= count; i++)
        {
            p = number%10;
            inverse[p-1] = i;
            number=number/10;
        }

       for(int i=0; i < count; i++)
       {
        System.out.println(inverse[i]);
       }

       scn.close();
        }


    }
    
}
