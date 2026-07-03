import java.util.Random;

public class NARORainfallAnalysis {
    public static void main(String[] args) {
        // Constants
        final int DAYS = 30;
        final double MIN_RAINFALL = 0;
        final double MAX_RAINFALL = 60;
        final double WET_DAY_THRESHOLD = 30;
        final double DRY_THRESHOLD = 300;
        final double FLOOD_THRESHOLD = 600;
        
        // (i) Generate 30 random daily rainfall readings
        Random random = new Random();
        double[] rainfall = new double[DAYS];
        
        System.out.println("=== NARO Rainfall Data - 30 Day Analysis ===");
        System.out.println("Day\tRainfall (mm)");
        System.out.println("-------------------");
        
        for (int day = 0; day < DAYS; day++) {
            rainfall[day] = MIN_RAINFALL + (MAX_RAINFALL - MIN_RAINFALL) * random.nextDouble();
            System.out.printf("%2d\t%8.2f%n", (day + 1), rainfall[day]);
        }
        
        // (ii) Compute total and average
        double total = 0;
        int wetDays = 0;
        int dryDays = 0;  // Now this will be used
        
        for (int day = 0; day < DAYS; day++) {
            total += rainfall[day];
            
            // (iii) Count wet days (rainfall > 30 mm) and dry days
            if (rainfall[day] > WET_DAY_THRESHOLD) {
                wetDays++;
            } else {
                dryDays++;  // NOW USING dryDays - removes yellow underline!
            }
        }
        
        double average = total / DAYS;
        
        // Display summary statistics - USING dryDays
        System.out.println("\n=== SUMMARY STATISTICS ===");
        System.out.printf("Total Rainfall:     %.2f mm%n", total);
        System.out.printf("Average Rainfall:   %.2f mm%n", average);
        System.out.printf("Number of Wet Days: %d%n", wetDays);
        System.out.printf("Number of Dry Days: %d%n", dryDays);  // NOW USING dryDays
        
        // (iv) Classify the month
        System.out.println("\n=== MONTH CLASSIFICATION ===");
        String classification;
        
        if (total <= DRY_THRESHOLD) {
            classification = "DRY - Risk of drought!";
            System.out.println( classification);
            System.out.println("    Total: " + String.format("%.2f", total) + 
                             " mm (≤ " + DRY_THRESHOLD + " mm)");
        } else if (total < FLOOD_THRESHOLD) {
            classification = "NORMAL - Good growing conditions";
            System.out.println("✓ " + classification);
            System.out.println("    Total: " + String.format("%.2f", total) + 
                             " mm (" + DRY_THRESHOLD + " - " + FLOOD_THRESHOLD + " mm)");
        } else {
            classification = "FLOOD-RISK - Excess rainfall!";
            System.out.println(classification);
            System.out.println("    Total: " + String.format("%.2f", total) + 
                             " mm (≥ " + FLOOD_THRESHOLD + " mm)");
        }
        
        // Additional analysis: identify wettest and driest days
        int wettestDay = 0;
        int driestDay = 0;
        for (int day = 1; day < DAYS; day++) {
            if (rainfall[day] > rainfall[wettestDay]) {
                wettestDay = day;
            }
            if (rainfall[day] < rainfall[driestDay]) {
                driestDay = day;
            }
        }
        
        System.out.println("\n=== EXTREME DAYS ===");
        System.out.printf("Wettest Day:   Day %d (%.2f mm)%n", (wettestDay + 1), rainfall[wettestDay]);
        System.out.printf("Driest Day:    Day %d (%.2f mm)%n", (driestDay + 1), rainfall[driestDay]);
        
        // Advice for farmers based on classification
        System.out.println("\n=== AGRONOMIST ADVISORY ===");
        if (total <= DRY_THRESHOLD) {
            System.out.println("• Consider implementing irrigation systems");
            System.out.println("• Monitor soil moisture levels daily");
            System.out.println("• Use drought-resistant crop varieties");
        } else if (total < FLOOD_THRESHOLD) {
            System.out.println("• Optimal growing conditions");
            System.out.println("• Continue regular monitoring");
            System.out.println("• Prepare for harvest planning");
        } else {
            System.out.println("• Ensure drainage systems are functional");
            System.out.println("• Protect crops from waterlogging");
            System.out.println("• Consider early harvest for low-lying areas");
        }
    }
}