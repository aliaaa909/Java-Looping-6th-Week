package WEEK6;

import java.util.Scanner;

public class MultiplicationTable {
    private int size;

    public MultiplicationTable(int size) {
        this.size = size;
    }

    public void displayTable() {
        if (size < 1 || size > 10) {
            System.out.println("Please enter a value between 1 and 10.");
            return;
        }

        System.out.println("\nMultiplication Table " + size + " x " + size + ":\n");

        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= size; j++) {
                System.out.print((i * j) + "\t");
            }
            System.out.println();
        }
    }
}
