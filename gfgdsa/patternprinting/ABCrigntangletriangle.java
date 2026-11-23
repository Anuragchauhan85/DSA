import java.util.Scanner;


public class ABCrigntangletriangle {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int n= sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                // System.out.print((char)(i+64)+" "); for A
                                                     //    BB
                                                     //    CCC
                                                     //    DDDD                                                  
                // System.out.print((char)(j+64)+" "); for A
                                                     //    AB
                                                     //    ABC
                                                     //    ABCD 
                                                     System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
