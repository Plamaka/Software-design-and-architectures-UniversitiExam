package Singleton;
import Factory.ExamTask;
import Factory.TaskFactory;
import Student.Student;

public class University {
	private static University instance;
	
	private University() {	
	}
	
	public static University getInstance() {

        if(instance == null) {
            instance = new University();
        }

        return instance;
    }
	
	public void conductExam(Student student) {

        student.arrive();

        ExamTask task =
                TaskFactory.createTask(student.getType());

        task.showTask();

        student.takeExam();

        System.out.println("-------------------");
    }
}
