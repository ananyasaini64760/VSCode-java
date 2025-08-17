public class Recursion8 {
        public static boolean[] map = new boolean[26];
    
        public static void remDuplicate(String str, int idx, String newString){
            if(idx == str.length()){
                System.out.println(newString);
                return;
            }

            char currChar = str.charAt(idx);
            if(map[currChar - 'a']){
                remDuplicate(str, idx+1, newString);
            }else{
                newString += currChar;
                map[currChar - 'a'] = true;
                remDuplicate(str, idx+1, newString);
            }
        }
        public static void main(String[] args) {
            String str = "abbccda";
            remDuplicate(str, 0, "");
        }
    }
    

