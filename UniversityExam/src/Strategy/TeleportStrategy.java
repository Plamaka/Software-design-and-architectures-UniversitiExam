package Strategy;

public class TeleportStrategy implements TravelStrategy {

    @Override
    public void arrive() {
        System.out.println("Телепортира се до университета.");
    }
}