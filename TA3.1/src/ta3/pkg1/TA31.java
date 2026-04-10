package ta3.pkg1;

import java.util.Scanner;
// import scanner from java util

public class TA31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // create scanner obj
        
        System.out.print("Enter Philippine peso: ");
        double php = sc.nextDouble();
        // asks for user input in php
        
        // PHP 43.33089 = 1 USD
        double usd = php / 43.33089;
        // converts php into usd (directly without extra variables)
      
        /*
        println is used to print then moves to the next line
        printf is formatted printing 
        
        based on the output, it asked for 6 decimals (except for koruna which was 5)
        \t means tab hehe its just for it to look the same as the sample output
        %n means next line
        
        in case we actually dont need the extra variables and we just gotta print
              we can just multiply directly inside printf
        */

        System.out.println("\nThe amount's equivalent to:");
        System.out.printf("US Dollar is\t: \t%.3f%n", usd);
        System.out.printf("Euro\t\t: \t%.6f%n", usd * 0.734719);
        System.out.printf("Yuan\t\t: \t%.6f%n", usd * 6.346934);
        System.out.printf("Koruna\t\t: \t%.5f%n", usd * 18.77263);
        System.out.printf("Krone\t\t: \t%.6f%n", usd * 5.449007);
        System.out.printf("Sheqel\t\t: \t%.6f%n", usd * 3.726334);
        System.out.printf("Dinar\t\t: \t%.6f%n", usd * 0.274588);

        sc.close(); // don't forget to close the scanner to free up resources~
    }
    
}
