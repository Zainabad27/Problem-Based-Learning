import java.util.ArrayList;
import java.util.Objects;

public class Students extends User {
    private ArrayList<Exam> Exams;
    private IQuizManager QuizManager;


    public Students(String name, int userId, String UniName, Semester semester, IQuizManager ExamManager) {
        super(name, userId, UniName, semester);
        this.QuizManager = ExamManager;
        Exams = new ArrayList<>();

    }


    public void EnrollInAExam(Exam exam) {

        ArrayList<Exam> OfferedExams = QuizManager.getScheduledExams();
//        System.out.println("This has gone");
        for (Exam e : OfferedExams) {
            if (Objects.equals(e.getExamSubject(), exam.getExamSubject()) && Objects.equals(e.semester.Department, exam.semester.Department) && e.semester.SemesterNumber == exam.semester.SemesterNumber) {
                System.out.println("Enrolled in " + e.getExamSubject() + " Successfully");
                this.Exams.add(e);
                return;
            }
        }

        System.out.println("The Exam you Are Trying To Enroll in is not Offered Currently.");
    }


    public void getAllEnrolledExams() {
        if (Exams.isEmpty()) {
            System.out.println(this.getName() + " is not currently enrolled in any exams.");
            return;
        }


        System.out.println(this.getName() + " is Enrolled in these Exams");
        for (Exam exam : Exams) {
            System.out.println(exam.getExamSubject() + "\n" + exam.semester.Department + "\nSemester: " + exam.semester.SemesterNumber);


        }
    }


    public void GetAllQuiz() {
        ArrayList<Quiz> ClassQuizzes = QuizManager.getScheduledQuizForAClass(this.Semester);
        if (ClassQuizzes.isEmpty()) {
            System.out.println("No Quiz Currently for " + this.Semester.Department + ": " + this.Semester.SemesterNumber);
            return;
        }
        System.out.println(this.getName() + " Quizzes");
        for (Quiz quiz : ClassQuizzes) {
            System.out.println(quiz.getQuizSubject() + "\n" + quiz.semester.Department + "\nSemester: " + quiz.semester.SemesterNumber);


        }
    }


    public void AttemptAQuiz(Quiz quiz) {
        // check if the quiz is even delayed for this student or not.
        ArrayList<Quiz> DueQuizess = QuizManager.getScheduledQuizForAClass(this.Semester);


        boolean CanAttempQuiz = false;
        for (Quiz q : DueQuizess) {
            if (q.equals(quiz)) {
                CanAttempQuiz = true;
                break;

            }
        }
        if (!CanAttempQuiz) {
            System.out.println(this.getName() + " cannot Attempt this Quiz.");
            if (DueQuizess.isEmpty()) {
                System.out.println(this.getName() + " has No Quiz Due");
                return;
            }


            System.out.println(this.getName() + " can only Attempt these Quizzes: ");
            for (Quiz q : DueQuizess) {

                System.out.println(q.getQuizSubject());
            }
            return;
        }


        // checking if quiz has already been taken by this student.

        ArrayList<AttempQuiz> AllAttempts = QuizManager.getAllQuizAttempts();

        for (AttempQuiz Attempt : AllAttempts) {
            if (Attempt.getStudent().equals(this)) {
                System.out.println(this.getName() + " has Already Attempt this Quiz.");
                return;
            }
        }



        // finally Attempt this quiz.
        AttempQuiz Attempt = new AttempQuiz(quiz);
        Attempt.AttempByStudent(this);
        QuizManager.AddQuizAttempt(Attempt);

        System.out.println(this.getName()+" Attempted "+quiz.getQuizSubject()+" Quiz.");

    }


    public void GetAllQuizResults(){
       ArrayList<AttempQuiz> AllAttemptedQuizes= QuizManager.getAllQuizAttempts();
       ArrayList<String> Results = new ArrayList<>();
       for (AttempQuiz Attempt : AllAttemptedQuizes) {
           if(Attempt.Checked){
               if(Objects.equals(Attempt.getStudent(),this)){
                   String Res=this.getName()+" Scored "+Attempt.getMarksScored()+" out of "+Attempt.Question.TotalMarks +" ,in "+Attempt.Question.getQuizSubject()+" Quiz.";
                   Results.add(Res);
               }
           }
       }


       if(!Results.isEmpty()){
           for(String Result:Results){
               System.out.println(Result);
           }
           return;
       }


        System.out.println(this.getName() + " has Not Attempted any Quiz yet.");
    }


}
