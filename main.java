/*THE QUESTION 

Given a double-precision number, , denoting an amount of money, use the NumberFormat class' getCurrencyInstance method to convert  into the US, Indian, Chinese, and French currency formats. Then print the formatted values as follows:

US: formattedPayment
India: formattedPayment
China: formattedPayment
France: formattedPayment
where  is  formatted according to the appropriate Locale's currency.

Note: India does not have a built-in Locale, so you must construct one where the language is en (i.e., English).

Input Format

A single double-precision number denoting .

Constraints

Output Format

On the first line, print US: u where  is  formatted for US currency.
On the second line, print India: i where  is  formatted for Indian currency.
On the third line, print China: c where  is  formatted for Chinese currency.
On the fourth line, print France: f, where  is  formatted for French currency.

Sample Input

12324.134
Sample Output

US: $12,324.13
India: Rs.12,324.13
China: ￥12,324.13
France: 12 324,13 €
Explanation

Each line contains the value of  formatted according to the four countries' respective currencies.
*/

//THE ANSWER

// Import standard Java libraries for input/output, collections, text formatting, 
// math operations, and regular expressions
import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

/**
 * Main class that formats a monetary amount into different international currency formats
 * and prints them to standard output.
 */
public class Solution {
    
    /**
     * Entry point of the program.
     * Reads a double value representing a payment amount, then formats and displays
     * it as currency for US, India, China, and France.
     */
    public static void main(String[] args) {
        // Create a Scanner object to read input from standard input (keyboard)
        Scanner scanner = new Scanner(System.in);
        
        // Read the next double value from input (the payment amount)
        double payment = scanner.nextDouble();
        
        // Close the scanner to prevent resource leaks
        scanner.close();

        // Create NumberFormat instances for different locales to format currency
        
        // US currency formatter using the predefined US locale
        // Will format as: $12,345.67
        NumberFormat us = NumberFormat.getCurrencyInstance(Locale.US);
        
        // Create a custom Locale for India (English language, India country)
        // Note: Locale.INDIA doesn't exist as a constant, so we build it manually
        Locale indiaLocale = new Locale("en", "IN");
        
        // India currency formatter using the custom locale
        // Will format as: ₹12,345.67 (or Rs. 12,345.67 depending on Java version)
        NumberFormat india = NumberFormat.getCurrencyInstance(indiaLocale);
        
        // China currency formatter using the predefined China locale
        // Will format as: ￥12,345.67 (or ¥12,345.67)
        NumberFormat china = NumberFormat.getCurrencyInstance(Locale.CHINA);
        
        // France currency formatter using the predefined France locale
        // Will format as: 12 345,67 € (space as thousands separator, comma as decimal)
        NumberFormat france = NumberFormat.getCurrencyInstance(Locale.FRANCE);
        
        // Print the formatted payment amount for each locale
        // The format() method converts the double to a properly formatted currency string
        
        // Print US formatted currency
        System.out.println("US: " + us.format(payment));
        
        // Print India formatted currency
        System.out.println("India: " + india.format(payment));
        
        // Print China formatted currency
        System.out.println("China: " + china.format(payment));
        
        // Print France formatted currency
        System.out.println("France: " + france.format(payment));
    }
}
