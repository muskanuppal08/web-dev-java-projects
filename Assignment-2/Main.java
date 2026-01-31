// =======================
// Question 1 & 2
// Encapsulation + Abstraction
// =======================
abstract class Student {

    // private data members (Encapsulation)
    private int rollNumber;
    private String name;
    private int semester;

    // static variable (Question 3)
    static String universityName;

    // final variable (Question 4)
    final int MAX_SEMESTER = 8;

    // static block
    static {
        universityName = "Lovely Professional University";
    }

    // constructor
    public Student(int rollNumber, String name, int semester) {
        this.rollNumber = rollNumber;
        setSemester(semester);
        this.name = name;
    }

    // getters & setters with validation
    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        if (semester < 0 || semester > MAX_SEMESTER) {
            System.out.println("Invalid semester. Setting to 1");
            this.semester = 1;
        } else {
            this.semester = semester;
        }
    }

    // abstract method (Abstraction)
    abstract double calculateGrade();

    // concrete method
    public void displayDetails() {
        System.out.println("Roll No: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Semester: " + semester);
    }

    // static method
    static void displayUniversityName() {
        System.out.println("University Name: " + universityName);
    }

    // final method
    final void showRules() {
        System.out.println("Rules: Attendance is mandatory. Max semester is " + MAX_SEMESTER);
    }
}

// =======================
// Question 6
// Interfaces
// =======================
interface SportsParticipant {
    void playSport();
}

interface CulturalParticipant {
    void performActivity();
}

// =======================
// Question 5
// Inheritance + Method Overriding
// =======================
class EngineeringStudent extends Student {

    private int internalMarks;
    private int externalMarks;

    public EngineeringStudent(int roll, String name, int sem, int internal, int external) {
        super(roll, name, sem);
        this.internalMarks = internal;
        this.externalMarks = external;
    }

    @Override
    double calculateGrade() {
        return (internalMarks * 0.4) + (externalMarks * 0.6);
    }

    // ❌ Cannot override final method
    /*
    void showRules() {
        System.out.println("Overriding not allowed");
    }
    */
}

class MedicalStudent extends Student {

    private int theoryMarks;
    private int practicalMarks;

    public MedicalStudent(int roll, String name, int sem, int theory, int practical) {
        super(roll, name, sem);
        this.theoryMarks = theory;
        this.practicalMarks = practical;
    }

    @Override
    double calculateGrade() {
        return (theoryMarks + practicalMarks) / 2.0;
    }
}

// =======================
// Question 7
// Multiple Inheritance using Interfaces
// =======================
class AllRounderStudent extends Student
        implements SportsParticipant, CulturalParticipant {

    private int academics;
    private int sports;
    private int cultural;

    public AllRounderStudent(int roll, String name, int sem,
                             int academics, int sports, int cultural) {
        super(roll, name, sem);
        this.academics = academics;
        this.sports = sports;
        this.cultural = cultural;
    }

    @Override
    double calculateGrade() {
        return (academics * 0.6) + (sports * 0.2) + (cultural * 0.2);
    }

    @Override
    public void playSport() {
        System.out.println("AllRounder student plays Football");
    }

    @Override
    public void performActivity() {
        System.out.println("AllRounder student performs Dance");
    }
}

// =======================
// Question 8 & 9
// Polymorphism + Late Binding
// =======================
public class Main {

    public static void main(String[] args) {

        // static members demonstration
        Student.displayUniversityName();

        System.out.println("\n--- Polymorphism & Late Binding ---");

        Student s;

        s = new EngineeringStudent(1, "Muskan", 6, 80, 90);
        System.out.println("Engineering Grade: " + s.calculateGrade());

        s = new MedicalStudent(2, "Pankaj", 5, 85, 88);
        System.out.println("Medical Grade: " + s.calculateGrade());

        s = new AllRounderStudent(3, "Aarav", 4, 85, 90, 88);
        System.out.println("AllRounder Grade: " + s.calculateGrade());

        System.out.println("\n--- Interface Runtime Polymorphism ---");

        SportsParticipant sp = new AllRounderStudent(4, "Riya", 3, 80, 85, 90);
        sp.playSport();
    }
}
