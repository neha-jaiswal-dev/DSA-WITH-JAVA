import java.util.Scanner;
public class FibonacciSeries{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n <= 0){
System.out.println("Please give a valid positive integer");
return;
}
int firstNumber=0;
int secondNumber=1;
for(int i=1;i <= n; i++){
System.out.print(firstNumber + " ");
int thirdNumber=firstNumber+secondNumber;
firstNumber=secondNumber;
secondNumber=thirdNumber;
}
}

}
