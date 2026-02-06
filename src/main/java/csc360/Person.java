package csc360;

public class Person {
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age) throws PersonException {
        setFirstName(firstName);
        setLastName(lastName);
        setAge(age);
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public void setFirstName(String firstName) throws PersonException {
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new PersonException("First name cannot be empty");
        }
        this.firstName = firstName.trim();
    }

    public void setLastName(String lastName) throws PersonException {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new PersonException("Last name cannot be empty");
        }
        this.lastName = lastName.trim();
    }

    public void setAge(int age) throws PersonException {
        if (age < 0) {
            throw new PersonException("Age cannot be negative");
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person: " + firstName + " " + lastName + ", " + age;
    }

    public Person makePerson(Person that) throws PersonException {
        // child gets this firstName, that lastName, age 0
        return new Person(this.firstName, that.lastName, 0);
    }
}
