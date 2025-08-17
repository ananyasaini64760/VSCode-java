
import java.util.*;

public class gpt01 {
    static String reverseString(String str){
    StringBuilder sb = new StringBuilder();

    for(int i = str.length()-1; i>=0; i--){
        sb.append(str.charAt(i));
    }
    return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String str = sc.nextLine();

        
        System.out.println(reverseString(str));
        sc.close();
    }
}
