package Factory;

public class TaskFactory {

    public static ExamTask createTask(String studentType) {

        switch(studentType) {

            case "Wonderkid":
                return new FunTask();

            case "FitnessManiac":
                return new ImpossibleTask();

            case "Kalitko":
                return new EasyTask();

            default:
                throw new IllegalArgumentException("Непознат тип студент!");
        }
    }
}
