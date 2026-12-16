import java.util.Scanner;
public class FactorialSA{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
long num=sc.nextLong();
long factorial=1;
if(num < 0){
System.out.println("Please don't give a negative number");
return;
}
for(int i=1;i<=num;i++){
factorial=factorial*i;
}
System.out.println(factorial);
}
}
