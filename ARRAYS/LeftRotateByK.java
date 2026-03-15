package ARRAYS;
import java.util.Scanner;

public class LeftRotateByK {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value of k and n");
        int k=sc.nextInt();
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.print("enter the elements of the array ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        LeftRotateByK obj =new LeftRotateByK();
        obj.leftRotate(arr,k);

        System.out.println("the left rotated array is ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }  
    public  static void leftRotate(int arr[],int k){
        int n=arr.length;
        if(n==0 || k==0){
            return;
        }
        k=k%n;
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);
    
    
    }
    public static void reverse(int arr[],int start ,int end){
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }

}
