//Question 3: Examination Management System
class Examination {

    void calculateResult() {
        System.out.println("General Examination Result");
    }
}

class TheoryExamination extends Examination {
    double written;
    double internal;

    TheoryExamination(double written, double internal) {
        this.written = written;
        this.internal = internal;
    }

    
    void calculateResult() {
        double result = (written * 0.80) + (internal * 0.20);
        System.out.println("Theory Examination Result: " + result);
    }
}

class PracticalExamination extends Examination {
    double practical;
    double viva;

    PracticalExamination(double practical, double viva) {
        this.practical = practical;
        this.viva = viva;
    }

  
    void calculateResult() {
        double result = (practical * 0.60) + (viva * 0.40);
        System.out.println("Practical Examination Result: " + result);
    }
}

class ProjectExamination extends Examination {
    double project;
    double presentation;

    ProjectExamination(double project, double presentation) {
        this.project = project;
        this.presentation = presentation;
    }

   
    void calculateResult() {
        double result = (project * 0.70) + (presentation * 0.30);
        System.out.println("Project Examination Result: " + result);
    }
}

public class ExamDemo {
    public static void main(String[] args) {

        Examination[] exams = new Examination[3];

        exams[0] = new TheoryExamination(90, 80);
        exams[1] = new PracticalExamination(85, 90);
        exams[2] = new ProjectExamination(95, 85);

        for (int i = 0; i < exams.length; i++) {
            exams[i].calculateResult();
        }
    }
}
