import java.util.Scanner;

public class Day87 {
    public static void main(String[] args) {
        Scanner hi = new Scanner(System.in);
        
        int n = hi.nextInt();
        int no [] = new int[n];
        
        for (int i = 0; i < no.length; i++){
            no [i] = hi.nextInt();
        }
        
        System.out.print("Masukkan indeks yang ingin diubah: ");
        int indeks = hi.nextInt();
        System.out.print("Masukkan angka baru: ");
        int baru = hi.nextInt();
        no[indeks] = baru;
        
        System.out.println("\nHasil: ");
        for (int j = 0; j < no.length; j++){
            System.out.println(no[j]);
        }
        
    }
}
