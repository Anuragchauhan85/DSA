import java.util.Scanner;

public class diamond {

    public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
               System.out.print("  ");
            }
            for( int m=1; m<=2*i-1; m++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for( int o=1; o<=n-1; o++){
             for(int k=1; k<=o; k++){
                System.out.print("  ");
            }
            for(int l=1; l<=2*n-2*o-1; l++){
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}