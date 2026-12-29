import java.util.Scanner;
public class SecondLargestElement{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n < 2 || n > 100000){
System.out.println("Please give a valid number");
return;
}
int arr[]=new int[n];
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}
int largest=arr[0];
int secondlargest=largest;
boolean found=false;
for(int i=1;i<arr.length;i++){
if(arr[i] > largest){
secondlargest=largest;
largest=arr[i];
found=true;
}
if(arr[i]<largest && (!found || secondlargest<arr[i])){
secondlargest=arr[i];
found=true;
}
}
System.out.println("Largest Element : "+ largest);
if(found){
System.out.println("SecondLargest Element : "+secondlargest);
}else{
System.out.println("Second Largest Element not found");
}
}
}
