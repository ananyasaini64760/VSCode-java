public class WrapperTypes {
    // boolean = boolean
    // byte = Byte
    // char = Character
    // float = float
    // int = Integer
    // long = long
    // short = short
    // double = Double
    public static void main(String[] args) {
        int x = 10;
        Integer y = 20; // Boxing
        Integer z = 20;
        System.out.println(x == y);
        System.out.println(y == z);
        y++; //Autoboxing (Unboxing Boxing) Java 5 
        System.out.println(y);
    }
}
