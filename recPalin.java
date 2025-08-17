import java.util.Scanner;

public class recPalin {
    static void palindrome(int num, int org, int result){
        if(num == 0){
            System.out.println(org == result?"Palindrome": "Not a palindrome");
            return;
        }
        int digit = num%10;
        result = result * 10 + digit;
        palindrome(num/10, org , result);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        System.out.println("Enter a number: ");
        num = sc.nextInt();
        palindrome(num, num, 0);
        sc.close();
    }
}
