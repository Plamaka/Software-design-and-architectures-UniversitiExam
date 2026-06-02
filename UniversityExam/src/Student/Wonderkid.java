package Student;
import Strategy.TravelStrategy;

public class Wonderkid implements Student {

    private TravelStrategy strategy;

    public Wonderkid() {
    }
    
    @Override
    public void getStrategy(TravelStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void takeExam() {
        System.out.println("Вундеркинд решава контролното.");
    }

    @Override
    public String getType() {
        return "Wonderkid";
    }

    @Override
    public void arrive() {
        strategy.arrive();
    }
}