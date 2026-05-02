// 7. Create a class Person with private fields, then create subclasses Student and Teacher, and display role-based details using proper encapsulation.
class Person {
    private String name;
    private String designation;

    Person(String name, String designation) {
        setName(name);
        setDesignation(designation);
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Name Can't Be Blank...");
        }
    }

    public void setDesignation(String designation) {
        if (designation != null && !designation.isEmpty()) {
            this.designation = designation;
        } else {
            System.out.println("Designation Can't Be Blank...");
        }
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }
}

class Student extends Person{
    Student(String name,String Designation){
        super(name, Designation);
    }

    public void display(){
        System.out.println("---------- Student Details ----------");
        System.out.println("Student Name: "+getName());
        System.out.println("Designation: "+getDesignation());
    }
}

class Teacher extends Person{
    Teacher(String name,String Designation){
        super(name, Designation);
    }

    public void display(){
        System.out.println("---------- Teacher Details ----------");
        System.out.println("Teacher Name: "+getName());
        System.out.println("Designation: "+getDesignation());
    }
}

class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Soumya RB", "Student of Class X");

        Teacher t1 = new Teacher("Soroj Kumar", "Computer Science Teacher");

        s1.display();
        t1.display();
    }
}