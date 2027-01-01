import java.util.Scanner;
public class SecondSmallestElement{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n < 1 || n > 100000){
System.out.println("Please give a valid number");
return;
}
int[] arr=new int[n];
for(int i=0;i<arr.length;i++){
arr[i]=sc.nextInt();
}
int smallest=arr[0];
int secondSmallest=arr[0];
boolean found=false;
for(int i=1;i<arr.length;i++){
if(arr[i] < smallest){
secondSmallest=smallest;
smallest=arr[i];
found=true;
}
if(arr[i] > smallest && (!found || arr[i]<secondSmallest)){
secondSmallest=arr[i];
found=true;
}
}
System.out.println("Smallest element is : "+smallest);
if(found){
System.out.println("Second Smallest element is :"+secondSmallest);
}else{
System.out.println("Second Smallest element are not found");
}
}
}






