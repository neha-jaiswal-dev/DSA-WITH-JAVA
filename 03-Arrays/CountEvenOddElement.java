import java.util.Scanner;
public class CountEvenOddElement{
public static  void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
if(n < 1 || n > 100000 ){
System.out.println("Please give a valid Number");
return;
}
int[] arr=new int[n];
for(int i=0;i<arr.length;i++){
arr[i]=sc.nextInt();
}
int evenCount=0;
int oddCount=0;
for(int i=0;i<arr.length;i++){
if(arr[i] % 2 == 0){
evenCount++;
}else{
oddCount++;
}
}
System.out.println("Even : "+evenCount);
System.out.println("Odd : "+ oddCount);
}
}
