package PrimitiveObject;

public class App {
    public static void main(String[] args) {
        Person person = new Person();
        Person p = person;
        person.name = "Mike";
        System.out.println(p.name);
    }

}
