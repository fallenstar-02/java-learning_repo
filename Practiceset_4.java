
import java.util.Scanner;

public class Practiceset_4 {
    public static void main(String[] args) {
        // int a = 4;
        
        // if (a = 5) { //if statement doesnt assign the value , it checks only condition 
        //     System.out.println("i am not 5");
        // }

        Scanner S = new Scanner (System.in) ;
        //  print tax on income 
        // System.out.print("enter income in lakhs : ");
        // float amount = S.nextFloat() ;
        // if (amount < 2.5) {
        //     System.out.println("tax = 0 %");
        // }
        // else if (2.5f <= amount && amount<= 5.0f ) {
        //     System.out.println("tax = 5 %");
        // }

        // else if (5.0f <= amount && amount <= 10.0f) {
        //     System.out.println("tax = 20 %");
        // }
        // else {
        //     System.out.println("tax = 30 %");
        // }
        
        // to check given year is a leap year or not
        int year = S.nextInt() ;
        if (year%400 == 0 ) {
            System.out.println("leap year");
        }
        else if (year % 100 == 0 ) {
            System.out.println("not a leap year");
        }
        else if (year%4 == 0) {
            System.out.println("leap year");
        }
        else {
            System.out.println("not a leap year");
        }

        // check whether website end with .com , .org or .in
        // String website = S.next() ;
        // if (website.endsWith(".com")){
        //     System.out.println("commercial website");
        // }
        // else if (website.endsWith(".org")) {
        //     System.out.println("orgnizational website");
        // }
        // else if (website.endsWith(".in")) {
        //     System.out.println("indian website");
        // }
    
    }   
}    