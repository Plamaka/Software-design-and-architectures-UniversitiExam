package Decorator;
import Strategy.TravelStrategy;
import Student.Student;

public class SuperConcentrationDecorator extends StudentDecorator {

    public SuperConcentrationDecorator(Student student) {
        super(student);
    }

    @Override
    public void takeExam() {
        System.out.println("Получава свръхконцентрация.");
        super.takeExam();
    }

	@Override
	public void getStrategy(TravelStrategy strategy) {
		// TODO Auto-generated method stub
		
	}
}