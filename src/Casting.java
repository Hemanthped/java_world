public class Casting {
    public static void main(String[] args) {
        int i = 5;
        long j = i;

        long x = 7;
        int k = (int) x;

        char c = Character.highSurrogate(-24);
        int b = c;
        System.out.println((int)c);

    }
}
