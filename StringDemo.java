public class StringDemo {

    public static void main(String[] args) {
        String name1 = "Ananya";
        String name2 = "Ananya";
        String name3 = new String("Ananya"); //.intern();
        String name4 = new String("Sajal");
        
        System.out.println(name1 == name2);
        System.out.println(name1 == name3); 
        System.out.println(name1 == name4);
    }
    
    
}
