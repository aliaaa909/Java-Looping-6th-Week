package WEEK6;

public class OddEvenSeries {
    public void displaySeries() {
        System.out.println("Odd and Even Numbers from 0 to 20:");
        for (int i = 0; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " is even");
            } else {
                System.out.println(i + " is odd");
            }
        }
    }
}
