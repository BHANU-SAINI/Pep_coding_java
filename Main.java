import java.util.*;
public class Main {
        public static void main (String[] args) 
    {
        
              Scanner scn = new Scanner(System.in);
              int t = scn.nextInt();
              for(int i=0; i<t; i++)
                   {     
                            int n = scn.nextInt();
                            int count= 0 ;
                            for( int upon = 2 ; upon <= Math.sqrt(n); upon++) 
                                {  
                                      if( n % upon == 0 )
                                       { count = count +1;
                                        break;} 
                                     
                                       
                                 } 

                                 if(count == 1)
                                 {
                                    System.out.println(n + " is noot prime "); 
                                 }
                                 else
                                 {
                                 System.out.println(n + " is  prime "); }
                      }
    }
}