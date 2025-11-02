package basics;

import java.util.Scanner;

public class EnumSwitchcase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a day of the week:");
        String input = sc.nextLine().toUpperCase();

        switch (input) {
            case "MONDAY":
                System.out.println("it is a working day");
                break;
            case "TUESDAY":
                System.out.println("it is a working day");
                break;
            case "WEDNESDAY":
                System.out.println("it is a working day");
                break;
            case "THURSDAY":
                System.out.println("it is a working day");
                break;
            case "FRIDAY":
                System.out.println("it is a working day");
                break;
            case "SATURDAY":
                System.out.println("it is a weekend");
                break;
            case "SUNDAY":
                System.out.println("it is a weekend");
                break;

            default:
                System.out.println("Invalid day entered");
                break;
        }
    }
}
