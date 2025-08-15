
package prelim;

import java.util.Scanner;

public class PRELIM {
    
    public static void main(String[] args) {
       
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter hourly wage: ");
        double hourlyWage = scanner.nextDouble();

        System.out.print("Enter hours worked: ");
        int hoursWorked = scanner.nextInt();

        double totalDailyPay = hourlyWage * hoursWorked;

        System.out.printf("Total daily pay: %.2f%n", totalDailyPay);

        scanner.close();
    }
}