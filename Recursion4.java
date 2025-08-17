import java.util.*;
public class Recursion4 {
    // Fibonacci: 0 1 1 2 3 5 8.....

    public static void printFib(int a, int b, int n){
        if(n ==0){
            return;
        }
        int c = a + b;
        System.out.print(c + " ");
        printFib(b, c, n-1);
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the number of digits: ");
        int n = sc.nextInt();
        
        int a = 0;
        int b = 1;
        System.out.print(a + " ");
        System.out.print(b + " ");

        
        printFib(0,1,n-2);

        sc.close();
    }
}
