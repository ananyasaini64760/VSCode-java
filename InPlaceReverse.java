import java.util.*;

public class InPlaceReverse {
    static String reverseString(String str) {
        char[] arr = str.toCharArray(); // Convert string to char array

        int left = 0;
        int right = arr.length - 1;

        // Swap characters from both ends
        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr); // Convert back to String
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        System.out.println("Reversed: " + reverseString(str));
        sc.close();
    }
}