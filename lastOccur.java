public class lastOccur {
    public static int solve(int n, int key, int[] v){
        int res = -1;
        for(int i = n - 1 ; i >= 0; i--){
            if(v[i] == key){
                res = i;
                break;
            }
        }
        return res;
    }
    public static void main(String[] args) {
        int[] v = {3, 4, 7, 7, 13, 13, 13, 20, 40};
        int key = 13;
        int n = 9;
        System.out.println(solve(n,key,v));
    }
}
