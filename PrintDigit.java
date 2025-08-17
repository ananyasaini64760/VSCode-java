public class PrintDigit {
    public static void main(String[] args) {
        int x = 123456;
        int cpy = x;
        int count = 0;

        while(cpy != 0){
            cpy = cpy / 10;
            count++;
        }

        while(x != 0){
            int pow = (int)Math.pow(10,count-1);
            System.out.println(x / pow);
            x = x % pow;
            count--;
        }
    }
}
