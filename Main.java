
import java.util.ArrayList;
import java.util.Scanner;

public class Main 
{
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc=new Scanner(System.in);
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("0. Exit");

            choice=readInteger("Enter your choice: ");

            switch (choice) 
            {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 0:
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 0 to 5.");
            }

        } while(choice != 0);
        sc.close();
    }
    public static int readInteger(String message) {

        while (true) 
        {
            System.out.print(message);

            try
            {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
    public static String readText(String message) 
    {

        while (true)
        {
            System.out.print(message);
            String value=sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.println("Input cannot be empty. Try again.");
        }
    }
    public static int readPositiveId() {

        while (true) {
            int id=readInteger("Enter Student ID: ");

            if (id > 0) {
                return id;
            }

            System.out.println("ID must be greater than zero.");
        }
    }
    public static int readAge() 
    {

        while (true) 
        {
            int age=readInteger("Enter Student Age: ");

            if (age >= 1 && age <= 120) {
                return age;
            }
            System.out.println("Age must be between 1 and 120.");
        }
    }
    public static Student findStudentById(int id) 
    {
        for (Student student:students) {
            if (student.getId()==id) {
                return student;
            }
        }

        return null;
    }
    public static void addStudent() 
    {

        System.out.println("\n--- Add New Student ---");
        int id=readPositiveId();

        if (findStudentById(id)!=null) 
        {
            System.out.println("Student ID already exists!");
            return;
        }

        String name=readText("Enter Student Name: ");
        int age=readAge();
        String course=readText("Enter Course: ");

        Student student=new Student(id, name, age, course);
        students.add(student);

        System.out.println("Student added successfully!");
    }

    public static void viewStudents() 
    {
        System.out.println("\n--- Student Records ---");
        if (students.isEmpty()) 
        {
            System.out.println("No student records found.");
            return;
        }

        for (Student student:students) {
            System.out.println(student);
        }
    }

    public static void searchStudent()
     {
        System.out.println("\n--- Search Student ---");
        int id= readPositiveId();
        Student student=findStudentById(id);
        if (student!=null) 
            {
            System.out.println("Student Found:");
            System.out.println(student);
        } 
        else 
        {
            System.out.println("Student not found!");
        }
    }
    public static void updateStudent()
     {

        System.out.println("\n--- Update Student ---");

        int id=readPositiveId();

        Student student=findStudentById(id);

        if (student==null) 
        {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("Current Details:");
        System.out.println(student);

        System.out.println("\nEnter New Details:");

        String name=readText("Enter New Name: ");
        int age=readAge();
        String course=readText("Enter New Course: ");

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);

        System.out.println("Student updated successfully!");
    }

    public static void deleteStudent() 
    {

        System.out.println("\n--- Delete Student ---");

        int id=readPositiveId();

        Student student=findStudentById(id);

        if (student !=null) {
            students.remove(student);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
}
