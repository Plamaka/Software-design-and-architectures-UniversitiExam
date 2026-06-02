package Factory;

public class FunTask implements ExamTask {

    @Override
    public void showTask() {
        System.out.println("Получи забавна задача.");
    }
}