import java.util.Scanner;
public class GCD{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int A=sc.nextInt();
int B=sc.nextInt();
if(A <= 0 || B<= 0){
System.out.println("Please enter valid positive Number");
return;
}
int gcd=1;
for(int i=1;i<=Math.min(A,B);i++){
if(A%i==0 && B%i==0){
if(i > gcd){
gcd=i;
}
}
}
System.out.println(gcd);
}
}




