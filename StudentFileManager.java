import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Collection;

public class StudentFileManager {
    private final Path filePath;

    public StudentFileManager(String fileName) {
        this.filePath = Paths.get(fileName);
    }

    public void saveStudents(Collection<Student> students) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Student student : students) {
                writer.write(student.getId() + "\t" + clean(student.getName()) + "\t"
                        + clean(student.getDepartment()) + "\t" + student.getCgpa());
                writer.newLine();
            }
        }
    }

    public void loadStudents(StudentService service) throws IOException {
        if (!Files.exists(filePath)) return;

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\t", -1);
                if (parts.length != 4) continue;
                try {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String department = parts[2];
                    double cgpa = Double.parseDouble(parts[3]);
                    service.addStudent(new Student(id, name, department, cgpa));
                } catch (IllegalArgumentException ex) {
                    System.err.println("Skipping invalid student record: " + line);
                }
            }
        }
    }

    private String clean(String value) {
        return value.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
    }
}
