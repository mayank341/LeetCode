// Q : take an array as input from the user and find the target x ,print the index:



package ARRAYS;
import
java.util.Scanner;

public class FindNumbers {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();


        }
        int target=sc.nextInt();
        for(int i=0;i<n;i++){
            if(arr[i]==target){
                System.out.println("target found at index :"+i);
                return;
            }
                  
        }
        System.out.println("target not found in the array");
    }
}
