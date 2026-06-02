package Strategy;

public class RunningStrategy implements TravelStrategy {

    @Override
    public void arrive() {
        System.out.println("Пристига с тичане и подскачане.");
    }
}
