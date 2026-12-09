
public class Day99{
  public static void main(String[]args){
    int prima =50;

    for(int i =1;i<=prima;i++){
      int faktor =0;
      for(int j =1;j<=i;j++){
        if(i%j==0){
          faktor++;
        }
      }
      if(faktor==2){
        System.out.print(i+" ");
      }
    }
  
  }
}
