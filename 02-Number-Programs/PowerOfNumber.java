import java.util.Scanner;
public class PowerOfNumber{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int A=sc.nextInt();
    int B=sc.nextInt();
    if(A <= 0 || B < 0){
      System.out.println("Please give a valid Number");
      return;
    }
    long result=1;
    for(int i=1; i<=B ; i++){
      result=result*A;
    }
    System.out.println(result);
  }
}
