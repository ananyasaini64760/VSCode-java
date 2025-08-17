public class SumOfDigits {
    
    public static void main(String[] args) {
        int x = 123456;
        int sum = 0;

        while(x != 0){
        int LastDigit = x % 10;
        sum = sum + LastDigit;
        x = x / 10;
        }
        System.out.println(sum);
    }
}
