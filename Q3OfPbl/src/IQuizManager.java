import java.util.ArrayList;

public interface IQuizManager {


    void ScheduleAnExam(Exam exam);

    void ScheduleAQuiz(Quiz quiz);

    ArrayList<Exam> getScheduledExams();

    ArrayList<Quiz> getScheduledQuizForAClass(Semester semester);


    void AddQuizAttempt(AttempQuiz AttempQuiz);

     ArrayList<AttempQuiz> getAllQuizAttempts();



    }
