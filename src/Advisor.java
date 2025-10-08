// Advisor.java

public class Advisor {
    // Data for advisor
    private static int advisorCounter = 0;
    private boolean isFree;
    private int advisorIDNumber;
    private int totalStudentsSeenByAdvisor = 0;
    private int timeRemainingForMeeting;
    private Student assignedStudent;
    // Default constructor
    public Advisor() {
        this.setAdvisorIDNumber();
        this.setIsFree(true);
    }
    // getIsFree
    public boolean getIsFree() {
        return isFree;
    }
    // getAdvisorIDNumber
    public int getAdvisorIDNumber() {
        return advisorIDNumber;
    }
    // getTotalStudentsSeenByAdvisor
    public int getTotalStudentsSeenByAdvisor() {
        return totalStudentsSeenByAdvisor;
    }
    // getTimeRemainingForMeeting
    public int getTimeRemainingForMeeting() {
        return timeRemainingForMeeting;
    }
    // getAssignedStudent
    public Student getAssignedStudent() {
        return assignedStudent;
    }
    // setAdvisorIDNumber
    public void setAdvisorIDNumber() {
        advisorCounter++;
        this.advisorIDNumber = advisorCounter;
    }
    // setIsFree
    public void setIsFree(boolean isFree) {
        this.isFree = isFree;
    }
    // setAssignedStudent
    public void setAssignedStudent(Student assignedStudent) {
        this.assignedStudent = assignedStudent;
        this.isFree = false;
    }
    // removeAssignedStudent
    public Student removeAssignedStudent() {
        Student tempStudent = this.assignedStudent;
        this.assignedStudent = null;
        this.setIsFree(true);
        this.totalStudentsSeenByAdvisor++;
        return tempStudent;
    }
    // setTimeRemainingForMeeting
    public void setTimeRemainingForMeeting(int timeRemainingForMeeting) {
        this.timeRemainingForMeeting = timeRemainingForMeeting;
    }
    // decrementTimeRemainingForMeeting
    public void decrementTimeRemainingForMeeting() {
        this.timeRemainingForMeeting--;
    }
    // toString
    public String toString() {
        return String.format("Advisor " + advisorIDNumber + " advises " + this.totalStudentsSeenByAdvisor + " students.");
    }
}