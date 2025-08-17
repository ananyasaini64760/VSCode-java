public class recFact {
    public static void fact(int num, int r){
            if(num == 1){
                System.out.println(r);
                return;
        }
        
        fact(num-1, r*num);
        
        
    }
    public static void main(String[] args) {
        fact(5, 1);
}
}
