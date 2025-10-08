// JuniorSoph.java

public class JuniorSoph extends Student {
    // Data for junior, sophmomore
    private String studentID;
    // Constructor w/ params int, AdvisingType
    public JuniorSoph(int arrivalTime, AdvisingType advType) {
        super(arrivalTime);
        this.setStudentType("JuniorSoph");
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