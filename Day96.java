import java.util.Scanner;

public class Day96 {

    public static double hitungLuasPersegi(double sisi) {
        System.out.print("Masukkan panjang sisi persegi: ");
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan angka untyk menghitu luas persegi :" );
        double sisi = sc.nextDouble();
        
        System.out.println("Luas persegi : " + hitungLuasPersegi(sisi));
        
        sc.close();
    }
}
