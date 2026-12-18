import java.util.Scanner;
public class PerfectNumber{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
if(num <= 0){
System.out.println("Please don't give a that type of number");
return;
}
if(num ==1){
System.out.println("Not perfect Number");
return;
}
int originalNo=num;
int sum=1;
for(int i=2 ; i<= num/i ; i++){
if(num%i==0){
if(i == num/i){
sum=sum+i;
}else{
sum=sum+i+(num/i);
}
}
}
if(originalNo==sum){
System.out.println("Perfect Number");
}else{
System.out.println("Not Perfect Number");
}
}
}
