import java.util.Scanner;

public class Day90 {
    static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        int p = input.nextInt();

        System.out.print("Masukkan lebar: ");
        int l = input.nextInt();

        int hasil = hitungLuas(p, l);
        System.out.println("Luas persegi panjang: " + hasil);

        input.close();
    }
}
