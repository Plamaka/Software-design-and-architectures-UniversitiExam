package Decorator;
import Strategy.TravelStrategy;
import Student.Student;

public class FastWritingDecorator extends StudentDecorator {

    public FastWritingDecorator(Student student) {
        super(student);
    }

    @Override
    public void takeExam() {
        System.out.println("Получава бързопис.");
        super.takeExam();
    }

	@Override
	public void getStrategy(TravelStrategy strategy) {
		// TODO Auto-generated method stub
		
	}
}
