import java.util.Scanner;
public class AverageOfThreeNumbers{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int oneNumber=sc.nextInt();
int twoNumber=sc.nextInt();
int threeNumber=sc.nextInt();
double avg=(oneNumber+twoNumber+threeNumber)/3.0;
System.out.print(avg);
}
}
