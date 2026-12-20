import java.util.Scanner;
public class CountFactors{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    if(n <= 0){
      System.out.println("Please give a valid positive number");
      return;
    }
    int count = 0;
    for(int i=1;i<=n/i;i++){
      if(n%i==0){
        if(i == n/i){
          count++;
        }else{
        count=count+2;
        }
      }
    }
    System.out.println(count);
  }
}
