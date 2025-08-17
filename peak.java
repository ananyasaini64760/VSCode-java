public class peak {
    public static int Peak(int[] nums, int n){
        
        for(int i = 0; i<n; i++){
            
            if((i == 0 || nums[i] > nums[i-1]) && (i == n - 1 || nums[i] > nums[i+1])){
                return i;
            }
        }
                return -1;
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7,8,5,1};
        int n = arr.length;
        System.out.println("The peak element is: " + Peak(arr, n));

    }
}
