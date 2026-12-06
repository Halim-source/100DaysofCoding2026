import java.util.*;
public class Day96 {
  static double luasp (double sisi) {
    
    return sisi * sisi ;

  
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    System.out.print("enter panjang sisi:");
    double sisi = sc.nextDouble();
        System.out.println("luas persegi :"+luasp(sisi));
  }
}