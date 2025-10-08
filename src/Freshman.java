// Freshman.java

public class Freshman extends Student {
    // Data for freshman
    private String studentID;
    // Constructor w/ params int, AdvisingType
    public Freshman(int arrivalTime, AdvisingType advType) {
        super(arrivalTime);
        this.setStudentType("Freshman");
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