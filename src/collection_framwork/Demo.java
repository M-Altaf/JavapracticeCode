

import java.util.*;


/* =======================
   STUDENT CLASS
   ======================= */
class Student implements Comparable<Student> {
    private int id;
    private String name;
    private int age;

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    // Comparable → Sort by ID
    @Override
    public int compareTo(Student s) {
        return this.id - s.id;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}

/* =======================
   COURSE CLASS
   ======================= */
class Course {
    private String courseName;

    public Course(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseName() {
        return courseName;
    }

    // Needed for HashSet uniqueness
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course c = (Course) o;
        return courseName.equalsIgnoreCase(c.courseName);
    }

    @Override
    public int hashCode() {
        return courseName.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return courseName;
    }
}

/* =======================
   COMPARATORS
   ======================= */
class NameComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s1.getName().compareToIgnoreCase(s2.getName());
    }
}

class AgeComparator implements Comparator<Student> {
    public int compare(Student s1, Student s2) {
        return s1.getAge() - s2.getAge();
    }
}

/* =======================
   MAIN CLASS
   ======================= */
class StudentCourseManagementSystem {

    static List<Student> students = new ArrayList<>();
    static Set<Course> courses = new HashSet<>();
    static Map<Student, List<Course>> enrollments = new HashMap<>();
    static Queue<Student> waitingQueue = new LinkedList<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;
        do {
            System.out.println("\n===== STUDENT COURSE MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Enroll Student in Course");
            System.out.println("4. Display Students");
            System.out.println("5. Display Courses");
            System.out.println("6. Sort Students");
            System.out.println("7. Remove Student (Iterator Demo)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addCourse();
                case 3 -> enrollStudent();
                case 4 -> displayStudents();
                case 5 -> displayCourses();
                case 6 -> sortStudents();
                case 7 -> removeStudent();
                case 0 -> System.out.println("Program Ended.");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    /* =======================
       ADD STUDENT
       ======================= */
    static void addStudent() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        Student s = new Student(id, name, age);
        students.add(s);
        waitingQueue.add(s);

        System.out.println("Student added successfully.");
    }

    /* =======================
       ADD COURSE
       ======================= */
    static void addCourse() {
        System.out.print("Enter Course Name: ");
        String cname = sc.nextLine();

        courses.add(new Course(cname));
        System.out.println("Course added successfully.");
    }

    /* =======================
       ENROLL STUDENT
       ======================= */
    static void enrollStudent() {
        if (students.isEmpty() || courses.isEmpty()) {
            System.out.println("Add students and courses first!");
            return;
        }

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Student found = null;
        for (Student s : students) {
            if (s.getId() == id) {
                found = s;
                break;
            }
        }

        if (found == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter Course Name: ");
        String cname = sc.nextLine();
        Course selected = new Course(cname);

        if (!courses.contains(selected)) {
            System.out.println("Course not found!");
            return;
        }

        enrollments.putIfAbsent(found, new ArrayList<>());
        enrollments.get(found).add(selected);

        System.out.println("Student enrolled successfully.");
    }

    /* =======================
       DISPLAY STUDENTS
       ======================= */
    static void displayStudents() {
        for (Student s : students) {
            System.out.println(s);
            System.out.println("Courses: " +
                    enrollments.getOrDefault(s, new ArrayList<>()));
        }
    }

    /* =======================
       DISPLAY COURSES
       ======================= */
    static void displayCourses() {
        for (Course c : courses) {
            System.out.println(c);
        }
    }

    /* =======================
       SORT STUDENTS
       ======================= */
    static void sortStudents() {
        System.out.println("1. Sort by ID");
        System.out.println("2. Sort by Name");
        System.out.println("3. Sort by Age");
        System.out.print("Choose: ");

        int opt = sc.nextInt();

        switch (opt) {
            case 1 -> Collections.sort(students);
            case 2 -> students.sort(new NameComparator());
            case 3 -> students.sort(new AgeComparator());
            default -> System.out.println("Invalid option!");
        }

        System.out.println("Students sorted.");
    }

    /* =======================
       ITERATOR DEMO
       ======================= */
    static void removeStudent() {
        System.out.print("Enter ID to remove: ");
        int id = sc.nextInt();

        Iterator<Student> itr = students.iterator();
        while (itr.hasNext()) {
            Student s = itr.next();
            if (s.getId() == id) {
                itr.remove();
                enrollments.remove(s);
                System.out.println("Student removed.");
                return;
            }
        }

    }

}

