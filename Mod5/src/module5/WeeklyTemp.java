package module5;

import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemp {

	public static void main(String[] args) {

    ArrayList<String> days = new ArrayList<>();
    ArrayList<Integer> temps = new ArrayList<>();

    days.add("Monday");
    temps.add(72);

    days.add("Tuesday");
    temps.add(75);

    days.add("Wednesday");
    temps.add(78);

    days.add("Thursday");
    temps.add(80);

    days.add("Friday");
    temps.add(77);

    days.add("Saturday");
    temps.add(74);

    days.add("Sunday");
    temps.add(71);

    Scanner input = new Scanner(System.in);

    System.out.print("Enter a day or type week: ");
    String choice = input.nextLine();

    if (choice.equalsIgnoreCase("week")) {

        int total = 0;

        for (int i = 0; i < days.size(); i++) {
            System.out.println(days.get(i) + ": " + temps.get(i));
            total += temps.get(i);
        }

        double average = (double) total / temps.size();
        System.out.printf("Weekly Average: %.2f%n", average);

    } else {

        for (int i = 0; i < days.size(); i++) {
            if (choice.equalsIgnoreCase(days.get(i))) {
    
            System.out.println(days.get(i) + ": " + temps.get(i));
            }
        }
    }

    input.close();
}

}
