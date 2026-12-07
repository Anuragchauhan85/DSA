package arrays;

import java.util.Scanner;

public class sumofarray {
    public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
        System.out.print("enter array size : ");
        int n= sc.nextInt();
        int[] arr=new int[n];
        System.out.print("print array elements : ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int sum=0;
        for(int i=0; i<arr.length; i++){
            sum += arr[i];
        }
        System.out.println("the sum of array is : "+sum);

        sc.close();
    }
}
