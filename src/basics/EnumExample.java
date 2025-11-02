package basics;
enum Day {
    MONDAY("working day"),
    TUESDAY("working day"),
    WEDNESDAY("working day"),
    THURSDAY("working day"),
    FRIDAY("working day"),
    SATURDAY("weekend"),
    SUNDAY("weekend");

    private String type;

    Day() {
        this.type = "";
    }

    Day(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

enum Numbers {
    ONE(1),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7);

    private int num;

    Numbers(int num) {
        this.num = num;
    }

    public int getNum() {
        return num;
    }
}

public class EnumExample {

    public static void main(String[] args) {

        for (Day day : Day.values()) {
            System.out.println(day + " is a " + day.getType());
        }
        System.out.println();
        for (Numbers number : Numbers.values()) {
            System.out.println(number + " has value " + number.getNum());
        }

        Day[] days = Day.values();
        Numbers[] numbers = Numbers.values();

        for (int i = 0; i < days.length; i++) {
            System.out.println("Day: " + days[i] + ", Number: " + numbers[i]);
        }

        



    }

}