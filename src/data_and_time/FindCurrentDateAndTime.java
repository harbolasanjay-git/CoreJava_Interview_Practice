package data_and_time;

public class FindCurrentDateAndTime {
    public static void main(String[] args) {
        //Print current Date
        System.out.println("Current Date = "+java.time.LocalDate.now());

        //Print current Time
        System.out.println("Current Time = "+java.time.LocalTime.now());

        //Print current Date and Time
        System.out.println("Current Date & Time = "+java.time.LocalDateTime.now());
    }
}
