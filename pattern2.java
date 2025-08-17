public class pattern2 {
    public static void main(String[] args) {
        int n=5;
        // *****
        // ****
        // ***
        // **
        // *
        // for(int i=1; i<=n;i++){
        //     for(int j=i;j<=n;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();

        //Alternative:

        // for (i = 1; i <= n; i++) {
        //     // inner loop to print spaces
        //     for (j = 1; j <= n - i; j++) {
        //         System.out.print("*");
        //     }
        //  System.out.println();
        // }

        //Alternative:
        for(int i=1;i<=n;i++){
            for(int j=n; j>=i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
        
    }
}
