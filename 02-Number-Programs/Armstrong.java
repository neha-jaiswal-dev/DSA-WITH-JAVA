import java.util.Scanner;
public class Armstrong{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
if(num < 0){
System.out.println("Please don't give a negative number");
return;
}
int originalNumber=num;
int count=0;
if(num==0){
count=1;
}
while(num != 0){
count++;
num=num/10;
}
num=originalNumber;
int digit=0;
int sum=0;
while(num != 0){
digit=num%10;
int power=1;
for(int i=1;i<=count;i++){
power=power*digit;
}
sum=sum+power;
num=num/10;
}
if(originalNumber==sum){
System.out.println("Armstrong Number");
}else{
System.out.println("Not Armstrong");
}
}
}






