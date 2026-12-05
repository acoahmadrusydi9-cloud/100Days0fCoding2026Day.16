import java.util.Scanner;

public class Day95{
    public static double tambah(double a, double b) {
	    return a + b;
    }
    public static double kurang(double a, double b){
        return a - b;
    }
    public static double kali(double a, double b){
        return a * b;
    }
    public static double bagi(double a, double b){
        if(b==0){
            return Double.NaN;
        }
        return a / b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan anka pertama : ");
        double angka1 = sc.nextDouble();
        System.out.print("Masukkan angka kedua  : ");
        double angka2 = sc.nextDouble();
        
        double hasilTambah = tambah(angka1, angka2);
        double hasilKurang = kurang(angka1, angka2);
        double hasilKali = kali(angka1, angka2);
        double hasilBagi = bagi(angka1, angka2);
        
        System.out.println("Hasil perhitungan Dari.....");
        System.out.println("Penjumlahan : " + hasilTambah);
        System.out.println("Pengurangan : " + hasilKurang);
        System.out.println("Perkalian   : " + hasilKali);
        
        
        if(Double.isNaN(hasilBagi)){
            System.out.println("Pembagian dengan angka nol tidak dapat di baca");
        } else {
            System.out.println("Pembagian   : " + hasilBagi);
        }
        
        sc.close();
        
        
    }
}
    
    
      
