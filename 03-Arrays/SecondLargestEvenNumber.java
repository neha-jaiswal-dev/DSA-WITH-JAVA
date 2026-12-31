import java.util.Scanner;
public class SecondLargestEvenNumber{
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
int largest=0;
int secondLargest=0;
boolean hasLargestEven=false;
boolean hasSecondLargestEven=false;
for(int i=0;i<arr.length;i++){
if(arr[i]%2==0){
if(!hasLargestEven){
largest=arr[i];
hasLargestEven=true;
}else if(arr[i]>largest){
secondLargest=largest;
largest=arr[i];
hasSecondLargestEven=true;
}else if(arr[i]<largest && (!hasSecondLargestEven || arr[i]>secondLargest)){
secondLargest=arr[i];
hasSecondLargestEven=true;
}
}
}
if(hasLargestEven){
System.out.println("Largest even number is : "+largest);
}else{
System.out.println("Largest even number not found");
}

if(hasSecondLargestEven){
System.out.println("Second largest even number is : "+secondLargest);
}else{
System.out.println("Second largest even number not found");
}
}
}








