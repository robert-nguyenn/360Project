package csc360;

public class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Hello, my name is " + name;
    }

    public static void main(String[] args) {
        Person p = new Person("Robert");
        System.out.println(p);
    }
}
