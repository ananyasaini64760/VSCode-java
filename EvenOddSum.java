public class EvenOddSum {
    public static void main(String[] args){
        int num = 876543;
        int pos = 0;
        int EvenSum = 0;
        int OddSum = 0;
        while(num != 0){
        int LastDigit = num % 10;
        pos++;
        if(pos % 2 == 0){
            EvenSum = EvenSum + LastDigit;
        }
        else{
            OddSum = OddSum + LastDigit;
        }
        num = num / 10;
    }
    System.out.println("Even Pos Sum = "+ EvenSum);
    System.out.println("Odd pos Sum = "+ OddSum);
    }
}
