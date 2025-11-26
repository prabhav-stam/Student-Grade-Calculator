public class Student {
    String name;
    String rollNo;
    int[] marks;

    public Student(String name, String rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public int getTotal() {
        int total = 0;
        for (int mark : marks) total += mark;
        return total;
    }

    public double getPercentage() {
        return getTotal() / (double) marks.length;
    }

    public String getGrade() {
        double percent = getPercentage();
        if (percent >= 90) return "A";
        else if (percent >= 75) return "B";
        else if (percent >= 50) return "C";
        else return "Fail";
    }
}
