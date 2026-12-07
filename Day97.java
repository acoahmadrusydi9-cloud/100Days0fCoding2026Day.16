import java.util.Scanner;

public class Day97 {

   public static long hitungFaktorial(int n) {
       if (n <= 1) {
            return 1;
        }
        return n * hitungFaktorial(n - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan bulat non-negatif: ");
        int angka = input.nextInt();

        if (angka < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
        } else {
            long hasil = hitungFaktorial(angka);
            System.out.printf("Faktorial dari %d (%d!) adalah %d%n", angka, angka, hasil);
        }

        input.close();
    }
}
