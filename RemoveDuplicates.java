import java.util.*;

public class RemoveDuplicates {
    
    static int[] removeDuplicates(int[] arr) {
        Set<Integer> set = new LinkedHashSet<>();
        for(int num : arr){
            set.add(num);
        }
        int[] result = new int[set.size()];
        int i = 0;
        for(int num : set){
            result[i++] = num;
        }
        return result;
        
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter array size: ");
        int n = sc.nextInt();
        
        int[] arr = new int[n];
        System.out.println("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int[] result = removeDuplicates(arr);
        
        System.out.println("Array after removing duplicates: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
        
        sc.close();
    }
}