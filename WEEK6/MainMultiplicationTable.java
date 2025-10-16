package WEEK6;
import java.util.Scanner;

public class MainMultiplicationTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number between 1 and 10: ");
        int n = scanner.nextInt();

        MultiplicationTable table = new MultiplicationTable(n);
        table.displayTable();

        scanner.close();
    }
}
