import java.util.*;

public class reverseSentence {
    static String reverse(String str){
        String[] words = str.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(int i = words.length-1; i>=0; i--){
            sb.append(words[i]);
            if(i!=0){
                sb.append(" ");
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.nextLine();

        System.out.println(reverse(sentence));
        sc.close();
    }
}
