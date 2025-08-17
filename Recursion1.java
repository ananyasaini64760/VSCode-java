public class Recursion1 {

    public static void printNumb(int num){
        if(num>5){
            return;
        }
        System.out.println(num);
        printNumb(num+1);
    }
    public static void main(String[] args) {
       printNumb(1);
    }
}
