import java.util.Scanner;
public class ReverseDigit{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
if(num<0){
System.out.println("Please don't give a negative number");
return;
}
int reverse=0;
while(num != 0){
int digit=num%10;
reverse=reverse*10+digit;
num=num/10;
}
System.out.println(reverse);
}
}
