package Decorator;
import Student.Student;

public abstract class StudentDecorator implements Student {

    protected Student student;

    public StudentDecorator(Student student) {
        this.student = student;
    }

    @Override
    public void takeExam() {
        student.takeExam();
    }

    @Override
    public String getType() {
        return student.getType();
    }

    @Override
    public void arrive() {
        student.arrive();
    }
}