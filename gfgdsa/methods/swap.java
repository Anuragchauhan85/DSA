 package methods;

import java.util.Scanner;

public class swap {

    public static int[] Swap(int a,int b){
//done with the help of array 
        return new int[]{b,a};
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter a : ");
        int a=sc.nextInt();
        System.out.println("enter b : ");
        int b=sc.nextInt();

        System.out.println("a : "+a+ ", b : "+b);
        int[]result= Swap(a,b);
        a=result[0];
        b=result[1];
        System.out.println("a : "+a+ ", b : "+b);
        sc.close();
    }
}