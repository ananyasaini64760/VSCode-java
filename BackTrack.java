public class BackTrack {
    static void AllPosAtoZ(int len, String result){
        if(result.length() == len){
            System.out.print(result + " ");
            return;
        }
        for(char alpha = 'A'; alpha <= 'Z'; alpha++){
            AllPosAtoZ(len, result + alpha);
        }
    }
    public static void main(String[] args) {
        AllPosAtoZ(2, "");
    }
}
