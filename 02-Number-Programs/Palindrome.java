import java.util.Scanner;
public class Palindrome{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
int reverse=0;
int originalNumber=num;
if(num < 0){
System.out.println("Please don't give a negative number");
return;
}
while(num != 0){
int digit=num%10;
reverse=reverse*10+digit;
num=num/10;
}
if(originalNumber == reverse){
System.out.println("Palindrome");
}else{
System.out.println("Not Palindrome");
}
}
}
