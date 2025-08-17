public class nested {
    public static void main(String[] args) {
        int first = 10;
        int second = 20;
        int third = 30;
        int fourth = 40;

        if(first > second){
            if(first > third){
                if(first > fourth){
                    System.out.println("First is greater.");
                }
                else{
                    System.out.println("Fourth is greater.");
                }
            }
            else{
                if(third > fourth){
                    System.out.println("Third is greater.");
                }
                else{
                    System.out.println("Fourth is greater.");
                }
            }
        }
        else{
            if(second > third){
                if(second > fourth){
                    System.out.println("Second is greater.");
                }
                else{
                    System.out.println("Fourth is greater.");
                }
            }
            else{
                if(third > fourth){
                    System.out.println("Third is greater.");
                }
                else{
                    System.out.println("Fourth is greater.");
                }
            }
        }
    }
}
