package arrays;

import java.util.Scanner;

public class printnegative {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter array size : ");
        int n= sc.nextInt();
        int[] arr=new int[n];
        System.out.print("print array elements : ");
        for(int i=0; i<arr.length; i++){
            arr[i]=sc.nextInt();
        }

        
        System.out.print("negative elements are : ");
        for(int i=0; i<arr.length; i++){
            if(arr[i]<0){
                System.out.print(+arr[i]+" ");
            }
        }
 
        sc.close();
    }
}
