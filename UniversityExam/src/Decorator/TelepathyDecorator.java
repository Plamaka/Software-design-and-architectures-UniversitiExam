package Decorator;
import Strategy.TravelStrategy;
import Student.Student;

public class TelepathyDecorator extends StudentDecorator {

    public TelepathyDecorator(Student student) {
        super(student);
    }

    @Override
    public void takeExam() {
        System.out.println("Получава телепатия.");
        super.takeExam();
    }

	@Override
	public void getStrategy(TravelStrategy strategy) {
		// TODO Auto-generated method stub
		
	}
}