// PartTimeAdvising.java

public class PartTimeAdvising extends AdvisingType {
    // Data for part time advising
    private static int partTimeCounter = 0;
    private String advisingNumber;
    // Default constructor
    public PartTimeAdvising() {
        super("PartTime");
        this.setAdvisingNumber();
    }
    // getAdvisingNumber
    public String getAdvisingNumber() { return this.advisingNumber; }
    // setAdvisingNumber
    public void setAdvisingNumber() {
        partTimeCounter++;
        this.advisingNumber = "PartTime" + partTimeCounter;
    }
}