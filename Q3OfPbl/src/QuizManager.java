import java.util.ArrayList;

public class QuizManager implements IQuizManager {
    private ArrayList<Exam> ScheduledExams;
    private ArrayList<Quiz> ScheduledQuizzes;
    private ArrayList<AttempQuiz> QuizAttempts;

    public QuizManager() {


        ScheduledExams = new ArrayList<>();
        ScheduledQuizzes = new ArrayList<>();
        QuizAttempts = new ArrayList<>();
    }

    public void AddQuizAttempt(AttempQuiz AttempQuiz) {
        if(AttempQuiz.Checked){
            System.out.println("Quiz already checked");
            return;
        }
        QuizAttempts.add(AttempQuiz);
    }
    public ArrayList<Exam> getScheduledExams() {
        return ScheduledExams;
    }

    @Override
    public void ScheduleAnExam(Exam exam) {
        ScheduledExams.add(exam);

    }

    public ArrayList<Exam> getScheduledExamsForAClass(Semester semester) {
        ArrayList<Exam> examsOfThisClass = new ArrayList<>();
        for (Exam exam : ScheduledExams) {
            if (exam.semester.Department == semester.Department && exam.semester.SemesterNumber == semester.SemesterNumber) {
                examsOfThisClass.add(exam);
            }
        }


        return examsOfThisClass;
    }

    public ArrayList<Quiz> getScheduledQuizForAClass(Semester semester) {
        ArrayList<Quiz> QuizzexOfThisClass = new ArrayList<>();
        for (Quiz quiz : ScheduledQuizzes) {
            if (quiz.semester.Department == semester.Department && quiz.semester.SemesterNumber == semester.SemesterNumber) {
                QuizzexOfThisClass.add(quiz);
            }
        }


        return QuizzexOfThisClass;
    }

    @Override
    public void ScheduleAQuiz(Quiz quiz) {
        ScheduledQuizzes.add(quiz);

    }
    @Override
    public ArrayList<AttempQuiz> getAllQuizAttempts() {
        return QuizAttempts;
    }
}
