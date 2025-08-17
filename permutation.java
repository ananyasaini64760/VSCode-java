import java.util.ArrayList;
import java.util.List;

public class permutation{

    public static void main(String[] args) {
        
        int[] nums = {1, 2, 3};
        List<List<Integer>> result = permute(nums);

        System.out.println("All permutations of [1,2,3]:");
        for (List<Integer> perm : result) {
            System.out.println(perm);
        }
    }



    public static List<List<Integer>> permute(int[] nums) {
        List<Integer> smallList = new ArrayList<>();
        List<List<Integer>> bigList = new ArrayList<>();
        helper(nums, smallList, bigList);
        return bigList;
    }

    public static void helper(int[] nums, List<Integer> smallList, List<List<Integer>> bigList) {
        if (smallList.size() == nums.length) {
            bigList.add(new ArrayList<>(smallList));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!smallList.contains(nums[i])) {
                smallList.add(nums[i]);
                helper(nums, smallList, bigList);
                smallList.remove(smallList.size() - 1);
            }
        }
    }
}