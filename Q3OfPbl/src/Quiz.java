import java.util.Date;

public class Quiz {
    private int QuizId;
    private String QuizSubject;
    public String QuizDate;
    public int TotalMarks;

    public Teacher Teacher;

   public Semester semester;

    public Quiz(int QuizId,String QuizSubject,String QuizDate,Teacher Teacher,int TotalMarks){
        this.QuizId=QuizId;
        this.QuizSubject=QuizSubject;
        this.QuizDate=QuizDate;
        this.Teacher=Teacher;
        this.semester=Teacher.Semester;
        this.TotalMarks=TotalMarks;
    }

    public int getQuizId() {
        return QuizId;
    }

    public String getQuizSubject() {
        return QuizSubject;
    }




}
