// Senior.java

public class Senior extends Student {
    // Data for senior
    private String studentID;
    // Constructor w/ params int, AdvisingType
    public Senior(int arrivalTime, AdvisingType advType) {
        super(arrivalTime);
        this.setStudentType("Senior");
        this.setAdvType(advType);
        this.setStudentID();
    }
    // getStudentID
    public String getStudentID() { return this.studentID; }
    // setStudentID
    public void setStudentID() {
        idCounter++;
        this.studentID = "CSUDH " + this.getStudentType() + idCounter;
    }
    // compareTo
    public int compareTo(Student o) {
        return o.getStudentType().compareTo(this.getStudentType());
    }
}