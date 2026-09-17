public class Student {

    private static final double MIN_GRADE = 0.0;
    private static final double MAX_GRADE = 5.0;
    private static final int NUMBER_OF_GRADES = 3;

    private final String studentId;
    private String name;
    private final double[] grades;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = isValidName(name) ? name : "Unnamed";
        this.grades = new double[NUMBER_OF_GRADES];
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public double getGrade(int index) {
        if (isValidIndex(index)) {
            return grades[index];
        }
        return -1;
    }

    public boolean setName(String newName) {
        if (isValidName(newName)) {
            this.name = newName;
            return true;
        }
        return false;
    }

    public boolean setGrade(int index, double value) {
        if (isValidIndex(index) && isValidGrade(value)) {
            grades[index] = value;
            return true;
        }
        return false;
    }

    public double getAverage() {
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / NUMBER_OF_GRADES;
    }

    private boolean isValidName(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private boolean isValidGrade(double value) {
        return value >= MIN_GRADE && value <= MAX_GRADE;
    }

    private boolean isValidIndex(int index) {
        return index >= 0 && index < NUMBER_OF_GRADES;
    }
}
