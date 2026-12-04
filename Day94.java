import java.util.Scanner;

public class Day94 {

    public static void cekKelulusan(int nilai) {
        
        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid. Masukkan angka antara 0 sampai 100.");
        } else if (nilai >= 75) {
            System.out.println("Selamat! Dengan nilai " + nilai + ", Anda dinyatakan LULUS.");
        } else {
            System.out.println("Maaf, dengan nilai " + nilai + ", Anda BELUM LULUS.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nilai ujian Anda: ");
        int nilaiInput = sc.nextInt();

        cekKelulusan(nilaiInput);

        sc.close();
    }
}
