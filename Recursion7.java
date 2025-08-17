public class Recursion7 {
    public static void moveAllX(String str, int idx, int count, String newString){
        if(idx == str.length()){
            for(int i=1; i<=count; i++){
                newString = newString + 'x';
            }
            System.out.println(newString);
        }
        char currChar = str.charAt(idx);
        if(currChar == 'x'){
            count++;
            moveAllX(str, idx+1, count, newString);
        }else{
            newString = newString + currChar;
            moveAllX(str, idx+1, count, newString);
        }
    }
    public static void main(String[] args) {
        String str = "abxcxd";
        moveAllX(str, 0, 0, "");
    }
}
