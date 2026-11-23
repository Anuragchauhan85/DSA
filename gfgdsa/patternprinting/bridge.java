import java.util.Scanner;

public class bridge {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int n= sc.nextInt();
        for(int a=1; a<=2*n+1; a++){
            System.out.print("* ");
        }
        System.out.println();
        for( int i = 1; i<=n; i++){

            for(int j=1; j<=n-i+1; j++){
                System.out.print("* ");
            }
            for(int k=1; k<=2*i-1; k++){
                System.out.print("  ");
            }
            
            for(int j=1; j<=n-i+1; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}
