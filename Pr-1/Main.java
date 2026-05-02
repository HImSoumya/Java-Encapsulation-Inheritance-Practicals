// 1. Create a class Person with private variables name and age, provide getters and setters, then create a subclass Student that adds marks and display all details using encapsulation.
class Person {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

class Student extends Person {
    private int marks;

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    void display() {
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Marks: " + getMarks());
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Soumya");
        s.setAge(20);
        s.setMarks(85);
        s.display();
    }
}