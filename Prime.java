import java.util.Scanner;

public class Prime {
    /**
     * @param args
     */
    public static void main(String[] args) {
        
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the starting prime no , i.e low ");
        int low = scn.nextInt();
                
        System.out.println("enter the upto print  prime no , i.e high ");
        int high = scn.nextInt();

        for(int i = low+1; i < high ; i++)
        {   /* not checking for 0 and 1  */
            boolean isprime= true;

                    for(int div=2; div <= Math.sqrt(i); div++)
                        {
                            if( i%div == 0 )
                            {   isprime= false;
                                break;
                            }
                        
                        }
           if(isprime)
                {
                    System.out.println(i + "is prime");
                }     
        }


    }
    
}
