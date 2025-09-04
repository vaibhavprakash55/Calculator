// WAP to Take input as DD MM YYYY(04 08 2021) in command line and calculate 
// number of days since 1 January 1970.

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DaysSince1970 {
    public static void main(String[] args) {

        if (args.length != 3) {
            System.out.println("Usage: java DaysSince1970 DD MM YYYY");
            return;
        }

        // Step 1: Read command line arguments
        int day = Integer.parseInt(args[0]);
        int month = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        // Step 2: Create date objects
        LocalDate startDate = LocalDate.of(1970, 1, 1); // Epoch start
        LocalDate inputDate = LocalDate.of(year, month, day);

        // Step 3: Calculate days difference
        long daysBetween = ChronoUnit.DAYS.between(startDate, inputDate);

        // Step 4: Print result
        System.out.println("Number of days since 1 Jan 1970: " + daysBetween);
    }
}

