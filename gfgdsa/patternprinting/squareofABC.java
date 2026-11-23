import java.util.Scanner;

public class squareofABC {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("give n : ");
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                // System.out.print((char)(j+96)+" "); for small letters
                // System.out.print((char)(j+64)+" "); for capital letters
            }
            System.err.println();
        }
sc.close();

    }
}
