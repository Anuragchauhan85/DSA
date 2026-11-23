import java.util.Scanner;

public class alterABCsquare {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("give n : ");
        int n = sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                // if(i%2==1){                                  for pattern
                //     System.out.print((char)(j+96)+" ");      abcd
                // }else{                                       ABCD
                //     System.out.print((char)(j+64)+" ");      abcd
                // }                                            ABCD
                // System.out.print((char)(j+96)+" "); for small letters
                // System.out.print((char)(j+64)+" "); for capital letters

                // if(i%2==1){                                  for pattern
                //     System.out.print((char)(i+96)+" ");      aaaa
                // }else{                                       BBBB
                //     System.out.print((char)(i+64)+" ");      cccc
                // }                                            DDDD
            }
            System.err.println();
        }
        sc.close();

    }
}