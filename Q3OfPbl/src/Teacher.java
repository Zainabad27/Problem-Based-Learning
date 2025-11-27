import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Teacher extends User {
    private IQuizManager QuizManager;
    private ArrayList<String> subjects;


    public Teacher(String name, int Id, String Subject, String UniName, IQuizManager ExamManager, Semester Semester) {
        super(name, Id, UniName, Semester);


        subjects = new ArrayList<>();
        this.QuizManager = ExamManager;
        this.subjects.add(Subject);


    }


    public void AddSubject(String subject) {
        subjects.add(subject);
    }

    public void ScheduleAnExam(Exam exam) {
        for (String subject : subjects) {
            if (exam.getExamSubject().equals(subject)) {
                QuizManager.ScheduleAnExam(exam);
                System.out.println(this.getName() + " Scheduled " + subject);
                return;
            }
        }

        System.out.println("Teacher Can only schedule an exam for the following subjects:  ");
        for (String subject : subjects) {
            System.out.println(subject);
        }


    }



    public void GradeQuizzes(){
        ArrayList<AttempQuiz> AllAttempts = QuizManager.getAllQuizAttempts();
        for(AttempQuiz Attempt : AllAttempts){
            if(Attempt.Question.Teacher.equals(this)){

                int MarksScored= ThreadLocalRandom.current().nextInt(0, Attempt.Question.TotalMarks);
                Attempt.CheckQuiz(MarksScored);
            }

        }


        System.out.println(this.getName()+" Has Graded All the Quizzes");
    }

    public void ScheduleAQuiz(Quiz quiz) {
        for (String subject : subjects) {
            if (quiz.getQuizSubject().equals(subject)) {
                QuizManager.ScheduleAQuiz(quiz);
                System.out.println(this.getName() + " Scheduled Quiz for " + subject);
                return;
            }
        }

        System.out.println(this.getName()+" Cannot Schedule quiz for " + quiz.getQuizSubject());


        System.out.println(this.getName()+" can only schedule an quiz for the following subjects:  ");
        for (String subject : subjects) {
            System.out.println(subject);
            System.out.println(this.Semester.Department);
            System.out.println(this.Semester.SemesterNumber);
        }

    }



}
