import java.util.*;

public class CheckPalin {
    static boolean checkPalin(String str){
        char[] arr = str.toCharArray();
        int left = 0;
        int right = arr.length-1;

        while(left < right){
            if(arr[left] != arr[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a String: ");
        String str = sc.nextLine();

        System.out.println("Output: " +checkPalin(str));
        sc.close();
    }
}
