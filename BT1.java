public class BT1 {

    public static int countSubsets(int[] ar, int sum, int idx){
        if (sum == 0){
           return 1; 
        }
        if(sum < 0){
            return 0;
        }
        if(idx == ar.length){
            return 0;
        }

        return countSubsets(ar, sum - ar[idx], idx + 1) + countSubsets(ar, sum, idx + 1);
    }
    public static void main(String[] args) {
        int[] ar = {20,10,15,5};
        System.out.println(countSubsets(ar, 25, 0));
    }
}
