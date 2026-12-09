import java.util.Scanner;

public class Day99 {

    public static boolean isPrima(int n) {
        if (n <= 1) {
            return false;
        }

        int jumlahFaktor = 0;

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                jumlahFaktor++;
            }
        }

        return jumlahFaktor == 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka: ");
        int angka = sc.nextInt();

        if (isPrima(angka)) {
            System.out.println(angka + " adalah BILANGAN PRIMA.");
        } else {
            System.out.println(angka + " BUKAN bilangan prima.");
        }

        sc.close();
    }
}
