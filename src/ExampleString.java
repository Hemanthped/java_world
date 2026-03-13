public class ExampleString {
    public static void main(String[] args) {
        String s = "Hi";
        String s1 = "Hello";

        boolean same = s.equals(s1);
        System.out.println(same);
        s1 = s1.toUpperCase();
        System.out.println(s1);
    }
}
