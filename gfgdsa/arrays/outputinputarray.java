package arrays;

import java.util.Scanner;

public class outputinputarray {
    public static void main(String[] args) {
        // int[] arr={2,1,4,7,3,9,8,6,5};

        // for(int i=0; i<arr.length; i++){
        //     System.out.print(arr[i]+" ");
        // }

        int[] karan=new int[7];
        //default values
        for(int i=0; i<karan.length; i++){
            System.out.print(karan[i]+" ");
        }

        //input
        Scanner sc=new Scanner(System.in);
        for(int i=0; i<karan.length; i++){
            karan[i]=sc.nextInt();
        }


         for(int i=0; i<karan.length; i++){
            System.out.print(2*karan[i]+" ");
        }

        sc.close();
    }
}
