import java.util.Scanner;

public class inversePepcoding2 {
    public static void main(String[] args){

        Scanner scn = new Scanner(System.in);
        System.out.println("enter the digit you want to find inverse off");
        int num = scn.nextInt();
        int number = num;

        int digit=0;
        int p = 0;
        int finalNumber = 0;
        int place = 1;


        while(number>0){
            p = number%10; //it will give last digit, meaning place in number
            place = (int)Math.pow(10,p-1);
            digit = digit + 1; //it will give that digit
            finalNumber = finalNumber + (digit * place);
            number = number/10;  //to remove last digit from number and update the value of number for next iteration 
            place = 1;
            

            
        }
        System.out.println("the inverese of" + num + "is" + finalNumber  );
    }
    
}
