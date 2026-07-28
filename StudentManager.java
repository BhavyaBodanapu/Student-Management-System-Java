import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {

    for (Student s : students) {
        if (s.id == student.id) {
            System.out.println("Student ID already exists!");
            return;
        }
    }

    students.add(student);
    System.out.println("Student Added Successfully!");
}

    // View Students
    public void viewStudents() {

    if (students.isEmpty()) {
        System.out.println("No Students Found!");
        return;
    }

    students.sort((s1, s2) -> s1.id - s2.id);

    for (Student s : students) {
        s.display();
    }
}

    // Search Student
    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.id == id) {
                System.out.println("\nStudent Found");
                s.display();
                return;
            }

        }

        System.out.println("Student Not Found!");
    }

    // Update Student
    public void updateStudent(int id, String newName, String newBranch, double newMarks) {

        for (Student s : students) {

            if (s.id == id) {

                s.name = newName;
                s.branch = newBranch;
                s.marks = newMarks;

                System.out.println("Student Updated Successfully!");
                return;
            }

        }

        System.out.println("Student Not Found!");
    }

    // Delete Student
    public void deleteStudent(int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).id == id) {

                students.remove(i);
                System.out.println("Student Deleted Successfully!");
                return;
            }

        }

        System.out.println("Student Not Found!");
    }

}