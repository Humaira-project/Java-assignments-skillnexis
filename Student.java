package week2;

public class Student {

    // Attributes
    String name;
    int rollNumber;
    String department;
    int age;

    // Method to display student information
    void displayInfo() {
        System.out.println("Student Details");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        // Creating an object
        Student s1 = new Student();

        // Assigning values
        s1.name = "Humaira";
        s1.rollNumber = 101;
        s1.department = "CSE";
        s1.age = 20;

        // Calling method
        s1.displayInfo();
    }
}

