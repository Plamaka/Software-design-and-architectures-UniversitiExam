package Student;
import Strategy.TravelStrategy;

public interface Student {

	void getStrategy(TravelStrategy strategy);
	
    void takeExam();

    String getType();

    void arrive();
}
