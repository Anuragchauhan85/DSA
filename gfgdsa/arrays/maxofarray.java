package arrays;

import java.util.Scanner;

public class maxofarray {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter array size : ");
        int n= sc.nextInt();
        int[] arr=new int[n];
        System.out.print("print array elements : ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        int max=Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("the max of array is : "+max);
        

        sc.close();
    }
}
