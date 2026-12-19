import java.util.Scanner;
public class GCDEuAl{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int A=sc.nextInt();
int B=sc.nextInt();
if(A <= 0 || B <= 0){
System.out.println("Please give a valid positive number");
return;
}
while(B != 0){
int remainder=A%B;
A=B;
B=remainder;
}
System.out.println(A);
}
}
