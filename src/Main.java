import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Come calculate your compound Interest");

         double principle;
         double rate;
         double year;
         double time;
         double result;

        System.out.print("Enter the principle: $ ");
        principle = scanner.nextDouble();
        System.out.print("Enter the rate(in decimal):");
        rate = scanner.nextDouble();
        System.out.print("Enter the year (number of compounding frequency): ");
        year = scanner.nextDouble();
        System.out.print("Time in years: ");
        time = scanner.nextDouble();

        double  base = 1 + (rate/year);
        double exponent = year*time;
        result = principle*Math.pow(base,exponent);

        System.out.printf("Your compound interest for %.1f is $ %,.2f",time,result);

        scanner.close();
    }
}
