package Student;
import Strategy.TravelStrategy;

public class FitnessManiac implements Student {

    private TravelStrategy strategy;

    public FitnessManiac() {
    }
    
    @Override
    public void getStrategy(TravelStrategy strategy) {
    	this.strategy = strategy;		
    }

    @Override
    public void takeExam() {
        System.out.println("Фитнес маниак решава контролното.");
    }

    @Override
    public String getType() {
        return "FitnessManiac";
    }

    @Override
    public void arrive() {
        strategy.arrive();
    }

}
