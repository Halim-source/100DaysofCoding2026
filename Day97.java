public class Day97 {
  public static void main(String[] args) {
    int a =1;
    rekursif(a);
  }
  private static void rekursif(int a){
    System.out.print(a+" ");
    if (a==10) {
      return;
    }
    rekursif(a+1);
    
  }
}