//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    IQuizManager examManager = new QuizManager();
    Semester sem3 = new Semester("IT", 3);
    Semester sem1 = new Semester("IT", 1);
    Teacher Sahar_Altaf = new Teacher("Sahar Altaf", 101, "Calculus", "Bahria Karachi Campus", examManager, sem1);
    Teacher Nasir_Khan = new Teacher("Nasir Khan", 101, "English", "Bahria Karachi Campus", examManager, sem3);
    Students S1 = new Students("Ahmed Ghulam", 1, "Bahria Karachi campus", sem3, examManager);


    Quiz quizOOP = new Quiz(110, "OOP", "07/04/2025", Sahar_Altaf, 5);
    Quiz quizCp = new Quiz(110, "OOP", "07/04/2025", Nasir_Khan, 5);
    Quiz quizPakStudies = new Quiz(110, "Pakistan Studies", "07/04/2025", Sahar_Altaf, 5);
    Quiz quizCalculus = new Quiz(110, "Calculus", "07/04/2025", Sahar_Altaf, 5);
    Quiz quizEnglish = new Quiz(110, "English", "07/04/2025", Nasir_Khan, 5);


    Sahar_Altaf.AddSubject("CP");
    Sahar_Altaf.AddSubject("OOP");
    Nasir_Khan.AddSubject("Pakistan Studies");


    Sahar_Altaf.ScheduleAQuiz(quizOOP);
    Sahar_Altaf.ScheduleAQuiz(quizCp);
    Nasir_Khan.ScheduleAQuiz(quizEnglish);
    Nasir_Khan.ScheduleAQuiz(quizPakStudies);

//
    S1.GetAllQuiz();
    S1.AttemptAQuiz(quizEnglish);

    Nasir_Khan.GradeQuizzes();


    S1.GetAllQuizResults();


}
