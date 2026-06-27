import java.util.*;

// =============================================
// OOP 4 Pillars:
// 1. Abstraction   -> abstract class Person
// 2. Encapsulation -> private fields + getters/setters
// 3. Inheritance   -> Student extends Person, UG/PG extends Student
// 4. Polymorphism  -> display() override in UG & PG
// =============================================

// ---- Class 1: Abstract Class (Abstraction) ----
abstract class Person {
    protected String name;
    protected int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract void display();
}

// ---- Class 2: Course (Diagram er Course class) ----
class Course {
    private String courseName;
    private String courseCode;
    private int credit;

    Course(String courseName, String courseCode, int credit) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credit = credit;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseInfo() {
        return "Course: " + courseName + " | Code: " + courseCode + " | Credit: " + credit;
    }
}

// ---- Class 3: GradeCalculator (Helper) ----
class GradeCalculator {
    public static String calculate(double marks) {
        if (marks >= 80) return "A+ (CGPA 4.00)";
        else if (marks >= 75) return "A (CGPA 3.75)";
        else if (marks >= 70) return "A- (CGPA 3.50)";
        else if (marks >= 65) return "B+ (CGPA 3.25)";
        else if (marks >= 60) return "B (CGPA 3.00)";
        else if (marks >= 55) return "B- (CGPA 2.75)";
        else if (marks >= 50) return "C+ (CGPA 2.50)";
        else if (marks >= 45) return "C (CGPA 2.25)";
        else if (marks >= 40) return "D (CGPA 2.00)";
        else return "F (CGPA 0.00)";
    }
}

// ---- Class 4: Student (Encapsulation + Inheritance) ----
class Student extends Person {

    private double marks;
    private String grade;
    private Course course; // enrolled in Course (diagram relation)

    Student(String name, int id, double marks) {
        super(name, id);
        this.marks = marks;
        this.grade = GradeCalculator.calculate(marks);
        this.course = null; // not enrolled yet
    }

    public int getId() { return id; }
    public double getMarks() { return marks; }
    public String getGrade() { return grade; }
    public Course getCourse() { return course; }

    // Marks update -> grade auto-updates
    public void setMarks(double marks) {
        this.marks = marks;
        this.grade = GradeCalculator.calculate(marks);
        System.out.println("✔ Marks updated to " + marks + " | New Grade: " + this.grade);
    }

    // Enroll student in a course
    public void setCourse(Course course) {
        this.course = course;
        System.out.println("✔ Enrolled in: " + course.getCourseInfo());
    }

    @Override
    public void display() {
        System.out.println("Name: " + name +
                " | ID: " + id +
                " | Marks: " + marks +
                " | Grade: " + grade +
                " | Course: " + (course != null ? course.getCourseInfo() : "Not Enrolled"));
    }
}

// ---- Class 5: Undergraduate Student (Inheritance + Polymorphism) ----
class UndergraduateStudent extends Student {

    UndergraduateStudent(String name, int id, double marks) {
        super(name, id, marks);
    }

    @Override
    public void display() {
        System.out.print("[UG] ");
        super.display();
    }
}

// ---- Class 6: Postgraduate Student (Inheritance + Polymorphism) ----
class PostgraduateStudent extends Student {

    PostgraduateStudent(String name, int id, double marks) {
        super(name, id, marks);
    }

    @Override
    public void display() {
        System.out.print("[PG] ");
        super.display();
    }
}

// ---- Class 7: Main Controller ----
public class StdManager {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();

        // Menu shown only ONCE
        System.out.println("====== Student Management System ======");
        System.out.println("1. Add Undergraduate Student");
        System.out.println("2. Add Postgraduate Student");
        System.out.println("3. View All Students");
        System.out.println("4. Update Marks (Grade auto-updates)");
        System.out.println("5. Search Student by ID");
        System.out.println("6. Add Course");
        System.out.println("7. View All Courses");
        System.out.println("8. Enroll Student in Course");
        System.out.println("9. Exit");
        System.out.println("========================================");

        while (true) {
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name1 = sc.nextLine();
                    System.out.print("Enter ID: ");
                    int id1 = sc.nextInt();
                    System.out.print("Enter Marks (0-100): ");
                    double marks1 = sc.nextDouble();
                    students.add(new UndergraduateStudent(name1, id1, marks1));
                    System.out.println("✔ UG Student Added! Grade: " + GradeCalculator.calculate(marks1));
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name2 = sc.nextLine();
                    System.out.print("Enter ID: ");
                    int id2 = sc.nextInt();
                    System.out.print("Enter Marks (0-100): ");
                    double marks2 = sc.nextDouble();
                    students.add(new PostgraduateStudent(name2, id2, marks2));
                    System.out.println("✔ PG Student Added! Grade: " + GradeCalculator.calculate(marks2));
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        System.out.println("\n--- All Students ---");
                        for (Student s : students) {
                            s.display();
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to update marks: ");
                    int uid = sc.nextInt();
                    boolean found = false;
                    for (Student s : students) {
                        if (s.getId() == uid) {
                            System.out.println("Current Marks: " + s.getMarks()
                                    + " | Current Grade: " + s.getGrade());
                            System.out.print("Enter New Marks (0-100): ");
                            double newMarks = sc.nextDouble();
                            s.setMarks(newMarks);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Student ID " + uid + " not found!");
                    break;

                case 5:
                    System.out.print("Enter Student ID to search: ");
                    int sid = sc.nextInt();
                    boolean exists = false;
                    for (Student s : students) {
                        if (s.getId() == sid) {
                            s.display();
                            exists = true;
                            break;
                        }
                    }
                    if (!exists) System.out.println("Student ID " + sid + " not found!");
                    break;

                case 6:
                    sc.nextLine();
                    System.out.print("Enter Course Name: ");
                    String cName = sc.nextLine();
                    System.out.print("Enter Course Code: ");
                    String cCode = sc.nextLine();
                    System.out.print("Enter Credit: ");
                    int cCredit = sc.nextInt();
                    courses.add(new Course(cName, cCode, cCredit));
                    System.out.println("✔ Course Added: " + cCode);
                    break;

                case 7:
                    if (courses.isEmpty()) {
                        System.out.println("No courses found!");
                    } else {
                        System.out.println("\n--- All Courses ---");
                        for (Course c : courses) {
                            System.out.println(c.getCourseInfo());
                        }
                    }
                    break;

                case 8:
                    System.out.print("Enter Student ID: ");
                    int enrollId = sc.nextInt();
                    Student target = null;
                    for (Student s : students) {
                        if (s.getId() == enrollId) {
                            target = s;
                            break;
                        }
                    }
                    if (target == null) {
                        System.out.println("Student ID " + enrollId + " not found!");
                        break;
                    }
                    if (courses.isEmpty()) {
                        System.out.println("No courses available! Add a course first (option 6).");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter Course Code to enroll: ");
                    String enrollCode = sc.nextLine();
                    Course matchCourse = null;
                    for (Course c : courses) {
                        if (c.getCourseCode().equalsIgnoreCase(enrollCode)) {
                            matchCourse = c;
                            break;
                        }
                    }
                    if (matchCourse == null) {
                        System.out.println("Course Code '" + enrollCode + "' not found!");
                    } else {
                        target.setCourse(matchCourse);
                    }
                    break;

                case 9:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please choose 1-9.");
            }
        }
    }
}