import java.util.Scanner;

public class Day93 {
    public static void Garis() {
        System.out.println("===========================");
    }
    public static void Biodata(String nama, String prodi, String alamat) {
        Garis();
        System.out.println("Nama  : "+ nama);
        System.out.println("Prodi : "+ prodi);
        System.out.println("Alamat: "+ alamat);
        Garis();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan nama  : ");
        String nama= sc.nextLine();
        System.out.print("Masukkan prodi  : ");
        String prodi= sc.nextLine();
        System.out.print("Masukkan Alamat: ");
        String alamat= sc.nextLine();
      
        Biodata(nama, prodi, alamat);
        sc.close;
    }
}
