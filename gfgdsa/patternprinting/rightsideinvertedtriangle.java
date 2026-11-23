import java.util.Scanner;

public class rightsideinvertedtriangle {
    public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=1; i<=n; i++){

            for(int j=0; j<=i; j++){
                System.out.print("  ");
            }
            for( int m=1; m<=n-i+1; m++){
                System.out.print("* ");
            }

            System.out.println();
        }
        sc.close();
    }
}
