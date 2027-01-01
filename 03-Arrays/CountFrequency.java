import java.util.Scanner;
public class CountFrequency{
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
boolean visited[]=new boolean[n];
for(int i=0;i<arr.length;i++){
int count=1;
if(!visited[i]){
for(int j=i+1;j<arr.length;j++){
if(arr[i]==arr[j]){
count++;
visited[j]=true;
}
}
System.out.println(arr[i]+" occurs "+count+" time ");

}
}
}
}
