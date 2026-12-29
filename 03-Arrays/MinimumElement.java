import java.util.Scanner;
public class MinimumElement{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n <= 0){
System.out.println("Please give a valid number");
return;
}
int arr[]=new int[n];
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}
int min=arr[0];
for(int i=1;i<arr.length;i++){
if(arr[i] < min){
min=arr[i];
}
}
System.out.println("Minimum Element : "+min);
}
}
