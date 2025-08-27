
package prelim.gallera;

import java.util.Scanner;

public class PrelimGallera {

    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter principal Amount: ");
        double amount = sc.nextDouble();
        
        System.out.print("Enter annual interest rate %: ");
        double rate = sc.nextDouble();
        
      // Calculate interest
        double interest = (amount * rate) / 100;
        
       
                
                  // Display result
        System.out.printf("Interest for one year: %.2f\n", interest);
        
       
        
    
}
}