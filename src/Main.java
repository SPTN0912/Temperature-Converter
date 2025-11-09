import java.sql.SQLOutput;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double temp;
        double newTemp;
        String unit;

        System.out.printf("Enter the temperature: ");
        temp = scanner.nextDouble();

        System.out.printf("Convert to Celsius or Fahrenheit? (C or F): ");
        unit = scanner.next().toUpperCase();

       newTemp = (unit.equals("C")) ? (temp -32) * 5 / 9 : (temp * 5 /9) + 32;
        System.out.printf("%.1f° %s" , newTemp,unit);

        scanner.close();

    }
}