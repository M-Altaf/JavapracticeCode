package collection_framwork;

import java.util.*;

public class Assignment_1 {

    // ================= STUDENT =================
    static class Student implements Comparable<Student> {
        int id;
        String name;
        int age;

        Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        @Override
        public int compareTo(Student s) {
            return Integer.compare(this.id, s.id);
        }

        @Override
        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Age: " + age;
        }
    }

    // ================= COURSE =================
    static class Course {
        String name;

        Course(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof Course)) return false;
            Course c = (Course) obj;
            return name.equalsIgnoreCase(c.name);
        }

        @Override
        public int hashCode() {
            return name.toLowerCase().hashCode();
        }

        @Override
        public String toString() {
            return name;
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Student> students = new ArrayList<>();
        Set<Course> courses = new HashSet<>();
        Map<Student, Set<Course>> studentCourses = new HashMap<>();
        Queue<Student> waitingQueue = new LinkedList<>();

        while (true) {
            System.out.println("\n===== MENU =====");
             System.out.println("1. Add Student");
              System.out.println("2. Add Course");
               System.out.println("3. Enroll Student in Course");
                System.out.println("4. View Students");
              System.out.println("5. View Courses");
             System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: // Add Student
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Student Age: ");
                    int age = sc.nextInt();
                    Student s = new Student(id, name, age);
                    students.add(s);
                    waitingQueue.add(s);
                    System.out.println("Student added successfully!");
                    break;

                case 2: // Add Course
                    System.out.print("Enter Course Name: ");
                    String cname = sc.nextLine();

                    Course c = new Course(cname);
                    courses.add(c);
                    System.out.println("Course added successfully!");
                    break;

                case 3: // Enroll Student
                    if (students.isEmpty() || courses.isEmpty()) {
                        System.out.println("Add students and courses first!");
                        break;
                    }

                    System.out.println("Select Student:");
                    for (int i = 0; i < students.size(); i++) {
                        System.out.println(i + ". " + students.get(i));
                    }
                    int sIndex = sc.nextInt();
                    sc.nextLine();

                    Student selectedStudent = students.get(sIndex);

                    System.out.println("Select Course:");
                    List<Course> courseList = new ArrayList<>(courses);
                    for (int i = 0; i < courseList.size(); i++) {
                        System.out.println(i + ". " + courseList.get(i));
                    }
                    int cIndex = sc.nextInt();

                    Course selectedCourse = courseList.get(cIndex);

                    studentCourses
                            .computeIfAbsent(selectedStudent, k -> new HashSet<>())
                            .add(selectedCourse);

                    System.out.println("Student enrolled successfully!");
                    break;

                case 4: // View Students
                    Collections.sort(students);
                    System.out.println("Students List:");
                    for (Student st : students) {
                        System.out.println(st);
                        Set<Course> scs = studentCourses.get(st);
                        if (scs != null) {
                            System.out.println("  Courses: " + scs);
                        }
                    }
                    break;

                case 5: // View Courses
                    System.out.println("Courses:");
                    for (Course co : courses) {
                        System.out.println(co);
                    }
                    break;

                case 6:
                    System.out.println("Exiting Program...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
