import java.io.FileWriter;
import java.io.IOException;

public class GradeCalculator {
    public static String generateReport(Student s) {
        return "Name: " + s.name +
                "\nRoll No: " + s.rollNo +
                "\nTotal Marks: " + s.getTotal() +
                "\nPercentage: " + String.format("%.2f", s.getPercentage()) +
                "\nGrade: " + s.getGrade();
    }

    public static void saveToFile(Student s) {
        try {
            FileWriter writer = new FileWriter("result.txt", true); // append mode
            writer.write(generateReport(s) + "\n------------------\n");
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
