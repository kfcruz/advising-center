// FullTimeAdvising.java

public class FullTimeAdvising extends AdvisingType {
    // Data for full time advising
    private static int fullTimeCounter = 0;
    private String advisingNumber;
    // Default constructor
    public FullTimeAdvising() {
        super("FullTime");
        this.setAdvisingNumber();
    }
    // getAdvisingNumber
    public String getAdvisingNumber() { return this.advisingNumber; }
    // setAdvisingNumber
    public void setAdvisingNumber() {
        fullTimeCounter++;
        this.advisingNumber = "FullTime" + fullTimeCounter;
    }
}