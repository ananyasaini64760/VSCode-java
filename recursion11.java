public class recursion11 {
    public static void show(int num){
  
        if(num == 0){
            return;
        }
        //  System.out.println(num);    on building stack 
        show(num-1);
        System.out.println(num);      //on stack fall
    }
    public static void main(String[] args) {
        show(5);
    }
}
