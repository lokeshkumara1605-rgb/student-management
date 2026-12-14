import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private final Map<Integer, Student> studentsById = new HashMap<>();
    private final Set<String> departments = new HashSet<>();

    // Method with parameters: adds a student after validating a unique ID.
    public void addStudent(Student student) {
        if (studentsById.containsKey(student.getId())) {
            throw new IllegalArgumentException("A student with this ID already exists.");
        }
        students.add(student);
        studentsById.put(student.getId(), student);
        departments.add(student.getDepartment());
    }

    // Method overloading: convenience method accepting individual values.
    public void addStudent(int id, String name, String department, double cgpa) {
        addStudent(new Student(id, name, department, cgpa));
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudent(int id) throws StudentNotFoundException {
        Student student = studentsById.get(id);
        if (student == null) {
            throw new StudentNotFoundException("No student found with ID " + id + ".");
        }
        return student;
    }

    public void updateStudent(int id, String name, String department, double cgpa)
            throws StudentNotFoundException {
        Student student = findStudent(id);
        student.setName(name);
        student.setDepartment(department);
        student.setCgpa(cgpa);
        rebuildDepartmentSet();
    }

    public void deleteStudent(int id) throws StudentNotFoundException {
        Student student = findStudent(id);
        students.remove(student);
        studentsById.remove(id);
        rebuildDepartmentSet();
    }

    public Set<String> getDepartments() {
        return new HashSet<>(departments);
    }

    public int getStudentCount() {
        return students.size();
    }

    public void save(StudentFileManager fileManager) throws IOException {
        fileManager.saveStudents(students);
    }

    private void rebuildDepartmentSet() {
        // Local variable scope: this variable exists only inside this method.
        Set<String> currentDepartments = new HashSet<>();
        for (Student student : students) {
            currentDepartments.add(student.getDepartment());
        }
        departments.clear();
        departments.addAll(currentDepartments);
    }
}
