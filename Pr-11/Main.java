// 11. Create a class Patient with private fields name, age, and disease, provide getters and setters, then create subclasses InPatient with roomNumber and dailyCharge and OutPatient with consultationFee, and calculate total bill.

class Patient {
    private String name;
    private int age;
    private String disease;

    Patient(String name, int age, String disease) {
        setName(name);
        setAge(age);
        setDisease(disease);
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    public void setDisease(String disease) {
        if (disease != null && !disease.isEmpty()) {
            this.disease = disease;
        }
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getDisease() { return disease; }
}

class InPatient extends Patient {
    private int roomNumber;
    private double dailyCharge;
    private int days;

    InPatient(String name, int age, String disease, int roomNumber, double dailyCharge, int days) {
        super(name, age, disease);
        this.roomNumber = roomNumber;
        this.dailyCharge = dailyCharge;
        this.days = days;
    }

    public double calculateBill() {
        return dailyCharge * days;
    }

    public void display() {
        System.out.println("------ InPatient Details ------");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Disease: " + getDisease());
        System.out.println("Room No: " + roomNumber);
        System.out.println("Total Bill: " + calculateBill());
    }
}

class OutPatient extends Patient {
    private double consultationFee;

    OutPatient(String name, int age, String disease, double consultationFee) {
        super(name, age, disease);
        this.consultationFee = consultationFee;
    }

    public double calculateBill() {
        return consultationFee;
    }

    public void display() {
        System.out.println("------ OutPatient Details ------");
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Disease: " + getDisease());
        System.out.println("Consultation Fee: " + consultationFee);
    }
}

public class Main {
    public static void main(String[] args) {
        InPatient ip = new InPatient("Rahul", 30, "Fever", 101, 2000, 3);
        OutPatient op = new OutPatient("Amit", 25, "Cold", 500);

        ip.display();
        System.out.println();
        op.display();
    }
}