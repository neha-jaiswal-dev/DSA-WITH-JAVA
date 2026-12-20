import java.util.Scanner;
public class LCM{
 public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int A=sc.nextInt();
   int B=sc.nextInt();
   if(A <=0 || B <= 0){
     System.out.println("Please give a valid positive Integre value");
     return;
   }
   long multiply=(long)A*B;
   while(B != 0){
     int remainder=A%B;
     A=B;
     B=remainder;
   }
   long result=multiply/A;
   System.out.println(result);
 }
  
}
  
