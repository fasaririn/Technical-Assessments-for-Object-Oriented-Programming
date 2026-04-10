package ta3.pkg2;

import java.util.Scanner;

public class TA32 {

    static final double USD_CONV = 43.33089;
    static final double EURO_CONV = 0.734719;
    static final double YUAN_CONV = 6.346934;
    static final double KORUNA_CONV = 18.77263;
    static final double KRONE_CONV = 5.449007;
    static final double SHEQEL_CONV = 3.726334;
    static final double DINAR_CONV = 0.274588;
    
    // to declare constant variables, use -> static final 
    // static = global 
    // final = constant
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        double php = sc.nextDouble();
        // asks for user input in php
        
        // convert php to usd using constant
        double usd = php / USD_CONV;

        // convert usd to other currencies using constants
        double euro = usd * EURO_CONV;
        double yuan = usd * YUAN_CONV;
        double koruna = usd * KORUNA_CONV;
        double krone = usd * KRONE_CONV;
        double sheqel = usd * SHEQEL_CONV;
        double dinar = usd * DINAR_CONV;
        
        // output 

        System.out.println("\nThe amount's equivalent to:");
        System.out.printf("US Dollar is\t: \t%.3f%n", usd);
        System.out.printf("Euro\t\t: \t%.6f%n", euro);
        System.out.printf("Yuan\t\t: \t%.6f%n", yuan);
        System.out.printf("Koruna\t\t: \t%.5f%n", koruna);
        System.out.printf("Krone\t\t: \t%.6f%n", krone);
        System.out.printf("Sheqel\t\t: \t%.6f%n", sheqel);
        System.out.printf("Dinar\t\t: \t%.6f%n", dinar);

        sc.close(); // don't forget to close the scanner to free up resources~
    }
}
