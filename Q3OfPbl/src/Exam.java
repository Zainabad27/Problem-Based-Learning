import java.util.ArrayList;
import java.util.Date;

public class Exam {
    private String ExamId;
    private String examSubject; //

    public int Duration;
    String ExamDate;
    private Teacher Teacher;
    Semester semester;




    public Exam(String ExamId, String examSubject, String examDate, int Duration,Teacher Teacher, Semester semester) {
        this.ExamId = ExamId;
        this.examSubject = examSubject;
        this.ExamDate = examDate;

        this.Duration = Duration;
        this.Teacher = Teacher;
        this.semester = semester;
    }

    public int getDuration() {
        return Duration;
    }
    public String getExamId() {
        return ExamId;

    }

    public String getExamSubject() {
        return examSubject;
    }


}
