import java.util.Scanner;

public class invertedtriangle {
    public static void main(String[] args) {
        // inverted star triangle
        // Scanner sc= new Scanner(System.in);

        // int n= sc.nextInt();

        // for(int i=1; i<=n; i++){
        //     for(int j=1; j<=n-i+1; j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // inverted abc triangle
        Scanner sc= new Scanner(System.in);

        int n= sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i+1; j++){
                // System.out.print(" " +(char)(i+64)); 
                // for AAAA
                //     BBB
                //     CC
                //     D
                System.out.print(" " +(char)(j+96)); 
                // FOR abcd
                //     abc
                //     ab
                //     a
            }
            System.out.println();
        }
        sc.close();
    }
}
