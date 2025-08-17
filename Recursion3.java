public class Recursion3 {
    // public static int calcfactorial(int n){
    //     if(n == 1 || n == 0){
    //         return 1;
    //     }
    //     int fact_num1 = calcfactorial(n-1);
    //     int fact_n = n * fact_num1;
    //     return fact_n;
    // }
    //
    // public static void main(String[] args) {
    //     int ans = calcfactorial(5);
    //     System.out.println(ans);
    // }
    public static void fact(int num, int result){
        if(num == 1){
            System.out.println(result);
            return;
        }

        fact(num-1, result * num);
    }
    public static void main(String[] args) {
        fact(5,1);
    }
}
