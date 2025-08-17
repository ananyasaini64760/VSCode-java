public class NumberPattern2 {
    public static void main(String[] args) {
        int i,j;
        int n=5;
        

        for(i=1;i<=n;i++){
            for(j=1;j<=n;j++){
                int k=i*j;
                if(k<10){
                    System.out.print("0");
                }
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }
}
