import java.util.Scanner;
public class PrimeNumberOpt{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
boolean isPrime=true;
if(num<=1){
System.out.println("Not Prime Number");
return;
}
for(int i=2;i<=num/i;i++){
if(num%i==0){
isPrime=false;
break;
}
}
if(isPrime){
System.out.println("Prime Number");
}else{
System.out.println("Not Prime Number");
}
}
}
