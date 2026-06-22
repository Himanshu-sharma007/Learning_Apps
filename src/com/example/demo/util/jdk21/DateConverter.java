package com.example.demo.util.jdk21;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

public class DateConverter {

	
    public static String convertToCustomFormat(String isoDateStr) {
        // Define the formatter for the desired output format
        DateTimeFormatter desiredFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        // Parse and format the date, handling null and invalid input
        return Optional.ofNullable(isoDateStr)
                .map(date -> {
                    try {
                        // Ensure the input format is complete by adding "T00:00:00Z" if necessary
                        if (!date.contains("T")) {
                            date = date.replace("Z", "") + "T00:00:00Z";
                        }

                        // Parse as ZonedDateTime and format to desired pattern
                        return ZonedDateTime.parse(date, DateTimeFormatter.ISO_DATE_TIME)
                                .format(desiredFormatter);
                    } catch (Exception e) {
                        // Return "Invalid date" if parsing fails
                        return "Invalid date";
                    }
                })
                .orElse("Invalid date"); // Handles null input
    }

    public static void main(String[] args) {
        // Example usages
        System.out.println(convertToCustomFormat("2024-06-26Z"));     // Output: 26.06.2024
        System.out.println(convertToCustomFormat("2024-06-26"));      // Output: 26.06.2024
        System.out.println(convertToCustomFormat(null));              // Output: Invalid date
        System.out.println(convertToCustomFormat("invalid-date"));    // Output: Invalid date
    }
}
