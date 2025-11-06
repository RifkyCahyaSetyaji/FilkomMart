


public class Method {
    public static void main(String[] args) {
        bilBesar();
        int a=5, b=10;
        bilK(a, b);
    }
    public static void bilBesar() {
        System.out.println("He, World!");
        System.out.println("2");
        
    }
    public static void bilK(int a, int b) {
        System.out.println("1");
        a+=b;
        System.out.println(a);
    }
}
