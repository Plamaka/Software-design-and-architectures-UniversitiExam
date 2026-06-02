package Factory;

public class ImpossibleTask implements ExamTask {

    @Override
    public void showTask() {
        System.out.println("Получи непонятна задача.");
    }
}