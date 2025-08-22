package rice;

import java.util.Scanner;

public class RICE {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double price = 45.75;
        double weight;
        
        System.out.print("Enter weight purchased: ");
        weight = sc.nextDouble();
        System.out.println("Total Cost: " +(weight*45.75));
    }
    
}
