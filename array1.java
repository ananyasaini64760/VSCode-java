public class array1 {
    public static int larg(int[] nums){
        int max = 0;
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(nums[i]>max){
                max = nums[i];
            }
        }
        return max;
    }
    

    public static void main(String[] args) {
        int[] nums = {2,5,3,4,6,1};
       
        System.out.println("Largest Element: "+larg(nums));
    }
}
