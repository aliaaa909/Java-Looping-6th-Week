package WEEK6;

public class ChickenSong {
    public void sing(int chicks) {
        for (int i = chicks; i > 0; i--) {
            System.out.println("Anak ayam turun " + i + " ,mati satu tinggal " + (i - 1));
        }
        System.out.println("Anak ayam turun 1, mati satu habis semua");
    }
}
