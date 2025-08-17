public class NumberPattern3 {
    public static void main(String[] args) {
        int i,j;
        int n=5;
        int count;

        for(i=0;i<n;i++){
            count=i+1;
            for(j=1;j<=n;j++){
                System.out.print(count++ +" ");
            }
            System.out.println();
        }
    }
}
