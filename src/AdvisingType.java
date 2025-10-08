// AdvisingType.java

abstract class AdvisingType {
    // Data for advising type
    private String advisingType;
    // Constructor w/ params String
    public AdvisingType(String advisingType) {
        this.setAdvisingType(advisingType);
    }
    // getAdvisingType
    public String getAdvisingType() { return advisingType; }
    // setAdvisingType
    public void setAdvisingType(String advisingType) { this.advisingType = advisingType; }
    // getAdvisingNumber
    abstract String getAdvisingNumber();
    // setAdvisingNumber
    abstract void setAdvisingNumber();
}