// ModelAdvisingCenter.java
import java.util.Scanner;

public class ModelAdvisingCenter {
    // main Driver
    public static void main(String[] args) throws Exception {
        // Create Scanner for keyboard input
        Scanner keyboard = new Scanner(System.in);
        // Variables for testing the AdvisingCenter class
        String deptName, outputFileName;
        int seed, numAdvisors, durationForArriving;

        // Read in department name
        System.out.printf("Please enter the department name of the advising center: ");
        deptName = keyboard.nextLine();
        // Read in seed
        System.out.printf("Please enter a seed value as an integer: ");
        seed = Integer.parseInt(keyboard.nextLine());
        // Read in number of advisors
        System.out.printf("Please enter the number of advisors for %s: ", deptName);
        numAdvisors = Integer.parseInt(keyboard.nextLine());
        // Read in number of minutes for keeping center open
        System.out.printf("Please enter the number of minutes to keep %s open: ", deptName);
        durationForArriving = Integer.parseInt(keyboard.nextLine());
        // Read in name of file to write data into
        System.out.printf("Please enter file name to write data into: " );
        outputFileName = keyboard.nextLine();

        // Create AdvisingCenter object
        AdvisingCenter ac = new AdvisingCenter(deptName, seed, numAdvisors);
        // Call openAdvisingCenter
        ac.openAdvisingCenter();
        // Call operateAdvisingCenter
        ac.operateAdvisingCenter(durationForArriving);
        // Call generateAdvisingCenterResults
        ac.generateAdvisingCenterResults(outputFileName);
        // Close Scanner
        keyboard.close();
    }
}