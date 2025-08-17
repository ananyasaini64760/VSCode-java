import java.util.*;
public class pattern5 {
    public static void main(String[] args) {
        
        // 1 
        // 2 3 
        // 4 5 6 
        // 7 8 9 10
        
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num= sc.nextInt();
        int i,j;
        int n=1;
        

        for(i=1;i<=num;i++){
            for(j=1;j<=i; j++){
                System.out.print(n+ " ");
            n++; 
            }
            System.out.println();
        }
    }
}
