public class recursionn{
    public static void SumOfDigit(int num, int sum){
        if(num == 0){
            System.out.println(sum);
            return;
        }

        SumOfDigit(num / 10, sum + num % 10);
    }

    public static void main(String[] args){
        int num = 12345;
        SumOfDigit(num, 0);
    }
}