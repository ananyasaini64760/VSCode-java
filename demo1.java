public class demo1 {
    public static void main(int x) {
        System.out.println("Hello int x");
    }

    public static void main() {
        System.out.println("Hello no args main");
    }
    public static void main(String[] args) {
        main();
        main(10);
        System.out.println("Hello java");
    }
}
