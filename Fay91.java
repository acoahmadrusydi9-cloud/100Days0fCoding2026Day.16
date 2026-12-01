import java.util.Scanner;

public class Day91 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] nilai = inputNilai(sc, 4);
        int total = hitungTotal(nilai);

        System.out.println("Total nilai: " + total);
        sc.close();
    }
    public static int[] inputNilai(Scanner sc, int jumlah) {
        int[] data = new int[jumlah];

        for (int i = 0; i < data.length; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            data[i] = sc.nextInt();
        }

        return data;
    }

    public static int hitungTotal(int[] data) {
        int sum = 0;
        for (int angka : data) {
            sum += angka;
        }
        return sum;
    }
}
