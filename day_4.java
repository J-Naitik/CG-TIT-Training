

public class cpgmi_4{

public static void calculateChange(int paid, int fare) {
    int change = paid - fare;
    int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};

    System.out.println("Change Owed: Rs " + change);

    for (int denomination : denominations) {
        int count = change / denomination;

        if (count > 0) {
            System.out.print(denomination + "x" + count + " | ");
        }

        change %= denomination;
    }
}








public static void calculateArrival(int hour, int minute, int duration) {
    int totalMinutes = (hour * 60) + minute + duration;

    int days = totalMinutes / 1440;
    int remainingMinutes = totalMinutes % 1440;

    int arrivalHour = remainingMinutes / 60;
    int arrivalMinute = remainingMinutes % 60;

    System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
            arrivalHour, arrivalMinute, days);
}


}
