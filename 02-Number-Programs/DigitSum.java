import java.util.Scanner;
public class DigitSum{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
int sum=0;
while(num != 0){
int data=num%10;
sum += data;
num=num/10;
}
System.out.println(sum);
}
}
