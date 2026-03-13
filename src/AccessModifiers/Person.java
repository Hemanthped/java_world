package AccessModifiers;

public class Person {
    public String name;

    public void sayHi(String name) {
        System.out.println("Hello I'm " + name);
    }

    public static void main(String[] args) {
        Main1 m = new Main1();
        m.main1();
    }

}
