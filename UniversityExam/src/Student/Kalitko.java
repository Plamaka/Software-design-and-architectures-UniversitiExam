package Student;
import Strategy.TravelStrategy;

public class Kalitko implements Student {

	private TravelStrategy strategy;

	public Kalitko() {
	}

	@Override
	public void getStrategy(TravelStrategy strategy) {
		this.strategy = strategy;
	}
	
	@Override
	public void takeExam() {
		  System.out.println("Калитко решава контролното.");
	}

	@Override
	public String getType() {
		return "Kalitko";
	}

	@Override
	public void arrive() {
		  strategy.arrive();
	}


}
