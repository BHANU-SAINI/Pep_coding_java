import java.util.Scanner;

public class fib {
    public static void main(String[] args) {
        System.out.println("enter how many fibonnaci you want");

        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();

        System.out.println(0);
        System.out.println(1);
            int count = 2;
            int i = 0;
            int x = 0;
            int y = 1;
        while (count<=n) {

            i = x+y;
            System.out.println(i);
            count = count + 1;
            x=y;
            y=i;
            


            
        }

    }
    
}
