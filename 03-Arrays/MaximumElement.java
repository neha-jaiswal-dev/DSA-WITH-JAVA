import java.util.Scanner;
public class MaximumElement{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n <= 0){
System.out.println("Please give avalid positive number");
return;
}
int arr[]=new int[n];
for(int i=0;i<arr.length;i++){
arr[i]=sc.nextInt();
}
int max=arr[0];
for(int i=1;i<arr.length;i++){
if(arr[i] > max){
max=arr[i];
}
}
System.out.println("Maximum element is : "+ max);
}
}
