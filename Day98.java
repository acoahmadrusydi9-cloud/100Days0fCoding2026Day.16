import java.util.Scanner;

public class Day98 {
    public static int finobacci(int n){
        if(n<=1){
            return n;
        }
        return finobacci(n-1)+finobacci(n-2);
    }
    public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah suku (N) : ");
        int n = sc.nextInt();
        
        System.out.println("Jumlah deret finobacci ( 1 - "+ n +" ) : ");
        for(int i= 1; i <= n;i++){
            System.out.print(finobacci(i)+ " ");
        }
    }
}
