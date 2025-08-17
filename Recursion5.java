import java.util.*;
public class Recursion5 {
    
    // x^n
    
    public static int calcPower(int x, int n){
        if(n == 0){
            return 1;
        }
        if(x == 0){
            return 0;
        }
        int xPownm1 = calcPower(x, n-1);
        int xPown = x * xPownm1;
        return xPown;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x,n;
        System.out.println("Enter a number: ");
        x=sc.nextInt();
        System.out.println("Give the number a power: ");
        n=sc.nextInt();
        int ans = calcPower(x,n);
        System.out.println(ans);

        sc.close();
    }
}
