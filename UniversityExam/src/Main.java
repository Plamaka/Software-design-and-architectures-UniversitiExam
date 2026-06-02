import Singleton.University;
import Student.Student;
import Student.Wonderkid;
import Student.FitnessManiac;
import Student.Kalitko;
import Strategy.RunningStrategy;
import Strategy.TeleportStrategy;
import Strategy.BusSleepingStrategy;
import Decorator.SuperConcentrationDecorator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Decorator.FastWritingDecorator;
import Decorator.TelepathyDecorator;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String command = "";
		ArrayList<Student> students = new ArrayList();
		University university = University.getInstance();
		
		System.out.println("Ще се явите ли на контролното?");//За да направиш избор се вкарва в конзолата само цифрата 
		System.out.println("1: Да");
		System.out.println("2: НЕ!!!");
		
		command = sc.nextLine();
		
		switch(command) {
			case "1" :
				break;
			case "2" :
				command = "End";
				System.out.println("Очакваме ви на поправката!");
				break;
			default:
                throw new IllegalArgumentException("НА ПОПРАВКА!!!");
		}
		
		while(command != "End") {
			System.out.println("Изберете тип студент:"); //За да избереш студент се вкарва в конзолата само цифрата 
			System.out.println("1. Вундеркинд");
			System.out.println("2. Фитнес маниак");
			System.out.println("3. Калитко");						
			command = sc.nextLine();
			
			Student student = null;
			switch(command) {
				case "1" :
					student = new Wonderkid();
					break;
				case "2" :
					student = new FitnessManiac();
					break;
				case "3" :
					student = new Kalitko();
					break;
				default:
	                throw new IllegalArgumentException("Непознат тип студент!");
			}
			
			System.out.println("Изберете начин на пристигане:"); //За да избереш начин на пристигане се вкарва в конзолата само цифрата 
			System.out.println("1. Тичане с подскачане");
			System.out.println("2. Телепортация");
			System.out.println("3. Спане в автобус");
			command = sc.nextLine();
			
			switch(command) {
				case "1" :
					student.getStrategy(new RunningStrategy());
					break;
				case "2" :
					student.getStrategy(new TeleportStrategy());
					break;
				case "3" :
					student.getStrategy(new BusSleepingStrategy());
					break;
				default:
	                throw new IllegalArgumentException("Непознат начин на пристигане!");
			}
			
			System.out.println("Добави суперсила:");//За да избереш суперсила се вкарва в конзолата само цифрата 
			System.out.println("1. Свръхконцентрация");
			System.out.println("2. Бързопис");
			System.out.println("3. Телепатия");
			command = sc.nextLine();
			
			switch(command) {
				case "1" :
					student = new SuperConcentrationDecorator(student);
					break;
				case "2" :
					student = new FastWritingDecorator(student);
					break;
				case "3" :
					student = new TelepathyDecorator(student);
					break;
				default:
	                throw new IllegalArgumentException("Непознат тип суперсила!");
			}
			
			students.add(student);
			
			System.out.println("Има ли още присъстващи студенти?");//За да направиш избор се вкарва в конзолата само цифрата 
			System.out.println("1: Да");
			System.out.println("2: Не");
			command = sc.nextLine();
			
			switch(command) {
				case "1" :
					break;
				case "2" :
					command = "End";
					break;

			}
			
		}
		
		for(var student : students) {
			university.conductExam(student);
		}
	}
}
