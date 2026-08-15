public class Student {

    private String studentID;
    private String name;
    private int age;
    private double assignmentScore;
    private double midtermScore;
    private double finalExamScore;

    public Student(String studentID, String name, int age,
                   double assignmentScore, double midtermScore,
                   double finalExamScore) {

        this.studentID = studentID;
        this.name = name;
        this.age = age;
        this.assignmentScore = assignmentScore;
        this.midtermScore = midtermScore;
        this.finalExamScore = finalExamScore;
    }

    // Getters
    public String getStudentID() {
        return studentID;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getAssignmentScore() {
        return assignmentScore;
    }

    public double getMidtermScore() {
        return midtermScore;
    }

    public double getFinalExamScore() {
        return finalExamScore;
    }

    // Setters
    public void setAssignmentScore(double assignmentScore) {
        this.assignmentScore = assignmentScore;
    }

    public void setMidtermScore(double midtermScore) {
        this.midtermScore = midtermScore;
    }

    public void setFinalExamScore(double finalExamScore) {
        this.finalExamScore = finalExamScore;
    }

    // Calculate Final Grade
    public double calculateFinalGrade() {

        return (assignmentScore * 0.30)
                + (midtermScore * 0.30)
                + (finalExamScore * 0.40);
    }

    // Letter Grade
    public String getLetterGrade() {

        double grade = calculateFinalGrade();

        if (grade >= 90)
            return "A";
        else if (grade >= 80)
            return "B";
        else if (grade >= 70)
            return "C";
        else if (grade >= 60)
            return "D";
        else
            return "F";
    }

    @Override
    public String toString() {

        return "ID: " + studentID
                + "\nName: " + name
                + "\nAge: " + age
                + "\nAssignment: " + assignmentScore
                + "\nMidterm: " + midtermScore
                + "\nFinal Exam: " + finalExamScore
                + "\nFinal Grade: " + String.format("%.2f", calculateFinalGrade())
                + "\nLetter Grade: " + getLetterGrade();
    }
}