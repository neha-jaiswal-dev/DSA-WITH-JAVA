import java.util.Scanner;
public class Factorial{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
long num=sc.nextLong();
long data=num;
if(num < 0){
System.out.println("Please don't givea negative number");
return;
}
if(num==0){
System.out.println(1);
return;
}
for(int i=1;i<num;i++){
data=data*(num-i);
}
System.out.println(data);
}
}
