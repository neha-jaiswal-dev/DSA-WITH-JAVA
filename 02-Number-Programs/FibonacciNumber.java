import java.util.Scanner;
public class FibonacciNumber{
static int fibonacci(int n){
if(n==0){
return 0;
}
if(n==1){
return 1;
}
return fibonacci(n-2)+fibonacci(n-1);
}

public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n <= 0){
System.out.println("Please give a positive integer number");
return;
}
for(int i=0;i<n;i++){
System.out.print(fibonacci(i) + " ");
}
}
}
