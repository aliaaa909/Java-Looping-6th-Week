package WEEK6;

class ReverseAlphabet {
    public void displayLetters() {
        System.out.println("Alphabet in reverse order (Z–A):");
        for (char letter = 'Z'; letter >= 'A'; letter--) {
            System.out.print(letter + " ");
        }
        System.out.println();
    }
}
