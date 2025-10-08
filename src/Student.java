// Student.java

abstract class Student implements Comparable<Student> {
    // Data for student
    public static int idCounter = 0;
    private int arrivalTimeAtAdvisingCenter;
    private int advisorStartTime;
    private int waitTime;
    private int meetingDuration;
    private int totalTimeAtAdvisingCenter;
    private AdvisingType advType;
    private String studentType;
    // Constructor w/ param int
    public Student(int arrivalTime) {
        this.setArrivalTimeAtAdvisingCenter(arrivalTime);
    }
    // getArrivalTimeAtAdvisingCenter
    public int getArrivalTimeAtAdvisingCenter() {
        return arrivalTimeAtAdvisingCenter;
    }
    // getAdvisorStartTime
    public int getAdvisorStartTime() {
        return advisorStartTime;
    }
    // getWaitTime
    public int getWaitTime() {
        return waitTime;
    }
    // getMeetingDuration
    public int getMeetingDuration() {
        return meetingDuration;
    }
    // getTotalTimeAtAdvisingCenter
    public int getTotalTimeAtAdvisingCenter() {
        return totalTimeAtAdvisingCenter;
    }
    // getAdvType
    public AdvisingType getAdvType() {
        return advType;
    }
    // getStudentType
    public String getStudentType() {
        return studentType;
    }
    // setArrivalTimeAtAdvisingCenter
    public void setArrivalTimeAtAdvisingCenter(int arrivalTimeAtAdvisingCenter) {
        this.arrivalTimeAtAdvisingCenter = arrivalTimeAtAdvisingCenter;
    }
    // setAdvisorStartTime
    public void setAdvisorStartTime(int advisorStartTime) {
        this.advisorStartTime = advisorStartTime;
        this.waitTime = this.advisorStartTime - this.arrivalTimeAtAdvisingCenter;
    }
    // setMeetingDuration
    public void setMeetingDuration(int meetingDuration) {
        this.meetingDuration = meetingDuration;
    }
    // setTotalTimeAtAdvisingCenter
    public void setTotalTimeAtAdvisingCenter(int endTime) {
        this.totalTimeAtAdvisingCenter = endTime - this.arrivalTimeAtAdvisingCenter;
    }
    // setAdvType
    public void setAdvType(AdvisingType advType) {
        this.advType = advType;
    }
    // setStudentType
    public void setStudentType(String studentType) {
        this.studentType = studentType;
    }
    // getStudentID
    public abstract String getStudentID();
    // setStudentID
    public abstract void setStudentID();
    // compareTo
    public abstract int compareTo(Student o);
}