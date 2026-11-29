import java.util.Scanner;

public class Day89 {
    public static String bacaBiodata(Scanner sc) {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Masukkan nama lengkap: ");
        String nama = sc.nextLine(); 
        return nama + " (" + umur + " tahun)";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String hasil = bacaBiodata(sc);
        System.out.println("Hasil: " + hasil);
        sc.close();
    }
}
