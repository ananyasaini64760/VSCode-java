public class pattern3 {
    public static void main(String[] args) {
       
        // 1 
        // 1 2 
        // 1 2 3 
        // 1 2 3 4 
        // 1 2 3 4 5 
            
       
        int i,j;
       int n=5;

       for(i=1; i<=n; i++){
        for(j=1; j<=i;j++){
            System.out.print(j+" ");
        }
        System.out.println();
       }
    }
}
