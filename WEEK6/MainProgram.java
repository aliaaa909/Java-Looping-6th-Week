package WEEK6;

import java.util.Scanner;

public class MainProgram {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=======================================");
            System.out.println("             LOOPING MENU              ");
            System.out.println("=======================================");
            System.out.println("= 1. Prime Numbers (0–20)             =");
            System.out.println("= 2. Odd and Even Numbers (0–20)      =");
            System.out.println("= 3. Alphabet in Reverse (Z–A)        =");
            System.out.println("= 4. Children’s Song: Little Chicks   =");
            System.out.println("= 5. Multiplication Table             =");
            System.out.println("= 0. Exit                             =");
            System.out.println("=======================================");
            System.out.print("-> Which menu would you like to try? ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("=======================================");
                    System.out.println("          PRIME NUMBERS (0–20)         ");
                    System.out.println("=======================================");
                    PrimeNumberSeries primeNumbers = new PrimeNumberSeries();
                    primeNumbers.displaySeries();
                    break;

                case 2:
                    System.out.println("=======================================");
                    System.out.println("       ODD & EVEN NUMBERS (0–20)       ");
                    System.out.println("=======================================");
                    OddEvenSeries oddEven = new OddEvenSeries();
                    oddEven.displaySeries();
                    break;

                case 3:
                    System.out.println("=======================================");
                    System.out.println("        ALPHABET IN REVERSE (Z–A)      ");
                    System.out.println("=======================================");
                    ReverseAlphabet alphabet = new ReverseAlphabet();
                    alphabet.displayLetters();
                    break;

                case 4:
                    System.out.println("=======================================");
                    System.out.println("     CHILDREN'S SONG: LITTLE CHICKS    ");
                    System.out.println("=======================================");
                    ChickenSong song = new ChickenSong();
                    System.out.print("Enter number of chicks: ");
                    int chicks = input.nextInt();
                    song.sing(chicks);
                    break;

                case 5:
                    System.out.println("=======================================");
                    System.out.println("         MULTIPLICATION TABLE          ");
                    System.out.println("=======================================");
                    System.out.print("Enter table size (1–10): ");
                    Scanner scanner = new Scanner(System.in);

                    int n = scanner.nextInt();

                    MultiplicationTable table = new MultiplicationTable(n);
                    table.displayTable();

                    break;

                case 0:
                    System.out.println("=======================================");
                    System.out.println("                EXIT                   ");
                    System.out.println("=======================================");
                    System.out.println("Exiting program... Goodbye!");
                    break;

                default:
                    System.out.println("=======================================");
                    System.out.println("            INVALID CHOICE             ");
                    System.out.println("=======================================");
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 0);

        input.close();
    }
}
