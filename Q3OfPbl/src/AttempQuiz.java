public class AttempQuiz {
    public Quiz Question;
    private int MarksScored;
    private Students Student;
    public boolean Checked = false;


    public AttempQuiz(Quiz Question) {
        this.Question = Question;


    }

    public void AttempByStudent(Students Student) {
        this.Student = Student;
    }


    public Students getStudent() {
        return Student;
    }

    public void CheckQuiz(int MarksScored) {
        this.MarksScored = MarksScored;
        Checked = true;

    }


    public int getMarksScored() {

        return MarksScored;
    }


}
