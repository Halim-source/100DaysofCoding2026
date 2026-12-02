import java.util.*;
public class Day92 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("masukkan angka desimal:");
        double angka =sc.nextDouble();

        System.out.println("=====Hasil Pembulatan=====");
        System.out.println("Angka awal : " + angka);
        System.out.println("Math.ceil  : " + Math.ceil(angka));
        System.out.println("Math.floor : " + Math.floor(angka));
        System.out.println("Math.round : " + Math.round(angka));

  
    }
}