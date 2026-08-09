import java.util.*;

class Course {
    String code;
    String title;
    String description;
    int capacity;
    int enrolled;
    String schedule;

    Course(String code, String title, String description, int capacity, String schedule) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.schedule = schedule;
        this.enrolled = 0;
    }

    void display() {
        System.out.println();
        System.out.println("Course Code : " + code);
        System.out.println("Title       : " + title);
        System.out.println("Description : " + description);
        System.out.println("Schedule    : " + schedule);
        System.out.println("Available Slots : " + (capacity - enrolled));
    }
}

class Student {
    int id;
    String name;
    ArrayList<Course> registeredCourses = new ArrayList<>();

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void registerCourse(Course course) {
        if (course.enrolled < course.capacity) {
            if (!registeredCourses.contains(course)) {
                registeredCourses.add(course);
                course.enrolled++;
                System.out.println("Course Registered Successfully.");
            } else {
                System.out.println("Already Registered.");
            }
        } else {
            System.out.println("Course Full.");
        }
    }

    void removeCourse(String code) {
        Iterator<Course> it = registeredCourses.iterator();

        while (it.hasNext()) {
            Course c = it.next();
            if (c.code.equalsIgnoreCase(code)) {
                it.remove();
                c.enrolled--;
                System.out.println("Course Removed Successfully.");
                return;
            }
        }

        System.out.println("Course Not Found.");
    }

    void displayRegisteredCourses() {
        System.out.println("\nRegistered Courses:");
        if (registeredCourses.isEmpty()) {
            System.out.println("No Courses Registered.");
            return;
        }

        for (Course c : registeredCourses) {
            System.out.println(c.code + " - " + c.title);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Course> courses = new ArrayList<>();

        courses.add(new Course("CS101", "Java Programming", "Java Basics", 3, "Mon 10AM"));
        courses.add(new Course("CS102", "Python", "Python Programming", 2, "Tue 11AM"));
        courses.add(new Course("CS103", "Database", "SQL Basics", 2, "Wed 2PM"));

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(id, name);

        while (true) {
            System.out.println("\n===== STUDENT COURSE REGISTRATION =====");
            System.out.println("1. Display Courses");
            System.out.println("2. Register Course");
            System.out.println("3. Remove Course");
            System.out.println("4. View Registered Courses");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    for (Course c : courses)
                        c.display();
                    break;

                case 2:
                    System.out.print("Enter Course Code: ");
                    String code = sc.next();

                    boolean found = false;

                    for (Course c : courses) {
                        if (c.code.equalsIgnoreCase(code)) {
                            student.registerCourse(c);
                            found = true;
                        }
                    }

                    if (!found)
                        System.out.println("Invalid Course Code.");
                    break;

                case 3:
                    System.out.print("Enter Course Code to Remove: ");
                    String remove = sc.next();
                    student.removeCourse(remove);
                    break;

                case 4:
                    student.displayRegisteredCourses();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}