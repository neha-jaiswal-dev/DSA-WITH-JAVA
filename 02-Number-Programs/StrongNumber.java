import java .util.Scanner;
public class StrongNumber{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
if(num <=0){
System.out.println("Please dont given that type of number");
return ;
}
int originalNumber=num;
int sum=0;
while(num != 0){
int digit=num % 10;
int factorial=1;
for(int i=digit;i>1;i--){
factorial=factorial*i;
}
sum=sum+factorial;
num=num/10;
}
if(sum==originalNumber){
System.out.println("Strong Number");
}else{
System.out.println("Not Strong Number");
}
}
}



