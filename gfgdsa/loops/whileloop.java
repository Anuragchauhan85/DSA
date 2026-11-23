import java.util.Scanner;

public class whileloop {
    public static void main(String[] args) {
        
        // for(int i=0; i<=10; i++){
        //     System.out.println(i);
        // }
        
        // int i=0;
        // while(i<=10){
        //     System.err.println(i);
        //     i++;
        // }

        // int i=0;
        // do{ 
        //     System.out.println(i);
        //     i++;
        // }while(i<=10);

        Scanner sc =new Scanner(System.in);

        int n= sc.nextInt();
        if(n==0) n=9;
        int count = 0;
        while(n != 0){
            n/=10;
            count++;
        }
          System.out.println(count);
        
          sc.close();
    }
}
