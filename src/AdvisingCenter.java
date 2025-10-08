// AdvisingCenter.java
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Random;

public class AdvisingCenter {
    // Data for advising center
    private Random randy;
    private PriorityQueue<Student> waitingQueue;
    private ArrayList<Student> processedStudents;
    private Advisor[] advisors;
    private String deptName;
    private int currentTime = 0;
    // Constructor w/ params String, int, int
    public AdvisingCenter(String deptName, int seed, int numAdvisors) {
        this.deptName = deptName;
        this.waitingQueue = new PriorityQueue<>(new StudentPriority());
        this.randy = new Random(seed);
        this.createAdvisors(numAdvisors);
        this.processedStudents = new ArrayList<>();
    }
    // createAdvisors
    public void createAdvisors(int numAdvisors) {
        this.advisors = new Advisor[numAdvisors];
        for(int i = 0; i < advisors.length; i++) { advisors[i] = new Advisor(); }
    }
    // openAdvisingCenter
    public void openAdvisingCenter() {
        // Simulate opening of advising center with early arriving students
        for(this.currentTime = 0; this.currentTime < 10; this.currentTime++) {
            int generatedNumber = 1 + randy.nextInt(31 - 1);
            if(generatedNumber < 5) {
                this.waitingQueue.add(new Senior(this.currentTime, new FullTimeAdvising()));
            }
            else if(generatedNumber < 6) {
                this.waitingQueue.add(new Senior(this.currentTime, new PartTimeAdvising()));
            }
            else if(generatedNumber < 14) {
                this.waitingQueue.add(new JuniorSoph(this.currentTime, new FullTimeAdvising()));
            }
            else if(generatedNumber < 16) {
                this.waitingQueue.add(new JuniorSoph(this.currentTime, new PartTimeAdvising()));
            }
            else if(generatedNumber < 29) {
                this.waitingQueue.add(new Freshman(this.currentTime, new FullTimeAdvising()));
            }
            else {
                this.waitingQueue.add(new Freshman(this.currentTime, new PartTimeAdvising()));
            }
        }
    }
    // operateAdvisingCenter
    public void operateAdvisingCenter(int durationForArriving) {
        // Variable to record time spent for arrivals
        int endArrivalsTime = this.currentTime + durationForArriving;
        // Variable to record students being advised
        Student tempStudent;
        // Process advising
        while(processedStudents.size() != Student.idCounter || this.currentTime < endArrivalsTime) {
            // If current time < endArrivalsTime, students arriving until center closes
            if(this.currentTime < endArrivalsTime) {
                int generatedNumber;
                for(int i = 0; i < 8; i++) {
                    generatedNumber = 1 + randy.nextInt(31 - 1);
                    if(generatedNumber < 6) {
                        this.waitingQueue.add(new Senior(this.currentTime, new FullTimeAdvising()));
                    }
                    else if(generatedNumber < 7) {
                        this.waitingQueue.add(new Senior(this.currentTime, new PartTimeAdvising()));
                    }
                    else if(generatedNumber < 15) {
                        this.waitingQueue.add(new JuniorSoph(this.currentTime, new FullTimeAdvising()));
                    }
                    else if(generatedNumber < 18) {
                        this.waitingQueue.add(new JuniorSoph(this.currentTime, new PartTimeAdvising()));
                    }
                    else if(generatedNumber < 29) {
                        this.waitingQueue.add(new Freshman(this.currentTime, new FullTimeAdvising()));
                    }
                    else {
                        this.waitingQueue.add(new Freshman(this.currentTime, new PartTimeAdvising()));
                    }
                }
            }
            // Check on busy advisors
            for(Advisor adv : advisors) {
                if(!adv.getIsFree()) {
                    adv.decrementTimeRemainingForMeeting();
                    if(adv.getTimeRemainingForMeeting() == 0) {
                        tempStudent = adv.getAssignedStudent();
                        tempStudent.setTotalTimeAtAdvisingCenter(this.currentTime);
                        processedStudents.add(tempStudent);
                        adv.removeAssignedStudent();
                    }
                }
            }
            // Check on open advisors
            for(Advisor adv : advisors) {
                if(adv.getIsFree() && !this.waitingQueue.isEmpty()) {
                    tempStudent = this.waitingQueue.poll();
                    tempStudent.setAdvisorStartTime(currentTime);
                    adv.setAssignedStudent(tempStudent);
                    int meetingDuration = 10 + randy.nextInt(21 - 10);
                    tempStudent.setMeetingDuration(meetingDuration);
                    adv.setTimeRemainingForMeeting(meetingDuration);
                }
            }
            // Increment current time
            this.currentTime++;
        }
    }
    // generateAdvisingCenterResults
    public void generateAdvisingCenterResults(String outputFileName) throws FileNotFoundException {
        // Create File object to write to
        File outputFile = new File(outputFileName);
        PrintWriter outputWriter = new PrintWriter(outputFile);
        // Print the data
        outputWriter.printf("Data for %s\n\n", this.deptName);
        // Summary data
        outputWriter.printf("Summary data\n");
        for(Advisor adv : advisors) {
            outputWriter.printf("%s\n", adv.toString());
        }
        // Number of students & total time per student type
        int numStudents = 0, numSeniors = 0, 
            numJuniorSophs = 0, numFreshmen = 0;
        int totalMeetingDurationStudents = 0, totalMeetingDurationSeniors = 0,
            totalMeetingDurationJuniorSophs = 0, totalMeetingDurationFreshmen = 0;
        for(Student st : processedStudents) {
            numStudents++; 
            totalMeetingDurationStudents += st.getMeetingDuration();
            if(st instanceof Senior) { 
                numSeniors++; 
                totalMeetingDurationSeniors += st.getMeetingDuration(); 
            }
            else if(st instanceof JuniorSoph) { 
                numJuniorSophs++; 
                totalMeetingDurationJuniorSophs += st.getMeetingDuration(); 
            }
            else { 
                numFreshmen++; 
                totalMeetingDurationFreshmen += st.getMeetingDuration(); 
            } // st instance of Freshman
        }
        outputWriter.printf("\n");
        // Write average total times for students
        outputWriter.printf("The average total time in office per students for %d Seniors is %.2f minutes.\n",
            numSeniors, (double)totalMeetingDurationSeniors / numSeniors);
        outputWriter.printf("The average total time in office per students for %d JuniorSophs is %.2f minutes.\n",
            numJuniorSophs, (double)totalMeetingDurationJuniorSophs / numJuniorSophs);
        outputWriter.printf("The average total time in office per students for %d Freshman is %.2f minutes.\n",
            numFreshmen, (double)totalMeetingDurationFreshmen / numFreshmen);
        outputWriter.printf("The average total time in office per students for %d Students is %.2f minutes.\n",
            numStudents, (double)totalMeetingDurationStudents / numStudents);
        outputWriter.printf("\n");
        // Write table for all processed students
        outputWriter.printf("%-20s %15s %15s %15s %12s %10s %12s %10s\n",
            "STUDENT ID", "STUDENT TYPE", "ADVISING TYPE", "ADVISING NUMBER", 
            "ARRIVAL TIME", "WAIT TIME", "MEETING TIME", "TOTAL TIME");
        for(Student st : processedStudents) {
            outputWriter.printf("%-20s %15s %15s %15s %12d %10d %12d %10d\n",
            st.getStudentID(), st.getStudentType(), st.getAdvType().getAdvisingType(), st.getAdvType().getAdvisingNumber(),
            st.getArrivalTimeAtAdvisingCenter(), st.getWaitTime(), st.getMeetingDuration(), st.getTotalTimeAtAdvisingCenter());
        }
        outputWriter.close();
    }
}