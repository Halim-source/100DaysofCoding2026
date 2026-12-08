public class Day98 {
  private static void rekursif(int a,int b,int batas){
    if (batas ==0) {
      return;
    }
    System.out.print(a+ " ");
    rekursif(b,a+b,batas -1);
  }

  public static void main(String[] args){
    int batas =10;
    int a =0;
    int b =1;
    rekursif(a,b,batas);
  }
}
