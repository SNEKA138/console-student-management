public class StudentService {

    private StudentRepository repo = new StudentRepository();

    public void addStudent(int id, String name, int age, String course) {
        if (repo.addStudent(new Student(id, name, age, course))) {
            System.out.println("Student added successfully");
        } else {
            System.out.println("Failed to add student");
        }
    }

    public void viewStudents() {
        if (repo.getAllStudents().isEmpty()) {
            System.out.println("No students found");
        } else {
            for (Student s : repo.getAllStudents()) {
                System.out.println(s);
            }
        }
    }

    public void searchStudent(int id) {
        Student s = repo.findById(id);
        if (s == null) {
            System.out.println("Student not found");
        } else {
            System.out.println(s);
        }
    }

    public void updateStudent(int id, String name, int age, String course) {
        if (repo.updateStudent(new Student(id, name, age, course))) {
            System.out.println("Student updated successfully");
        } else {
            System.out.println("Update failed");
        }
    }

    public void deleteStudent(int id) {
        if (repo.deleteStudent(id)) {
            System.out.println("Student deleted successfully");
        } else {
            System.out.println("Delete failed");
        }
    }

    // 📤 Export to Sheet
    public void exportStudents(String filePath) {
        if (repo.exportToCSV(filePath)) {
            System.out.println("Data exported to sheet successfully");
        } else {
            System.out.println("Failed to export data");
        }
    }
}
