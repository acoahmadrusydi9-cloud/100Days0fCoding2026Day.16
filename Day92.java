import java.util.Scanner;

public class Day92 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka desimal (gunakan titik atau koma sesuai locale): ");
        double angka = input.nextDouble();

        double hasilCeil = Math.ceil(angka);
        double hasilFloor = Math.floor(angka);
        long hasilRound = Math.round(angka);

        System.out.println("\n--- Hasil Pembulatan ---");
        System.out.println("Angka awal : " + angka);
        System.out.println("Math.ceil  : " + hasilCeil);
        System.out.println("Math.floor : " + hasilFloor);
        System.out.println("Math.round : " + hasilRound);

        input.close();
    }
}
