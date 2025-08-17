public class switchcase {

    public static void main(String[] args) {
        String item = "pizza";

        int result = switch(item){
            case "roll" -> 100;
            case "pizza" -> 200;
            case "burger" -> 50;
            case "drink" -> 75;
            default -> 0;
        };
        System.out.println(result);


        switch(item){
            case "roll" : System.out.println("100");
            break;

            case "pizza" : System.out.println("200");
            break;
        }

    }
}
