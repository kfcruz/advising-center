// StudentPriority.java
import java.util.Comparator;

public class StudentPriority implements Comparator<Student> {
    // compare
    @Override
    public int compare(Student o1, Student o2) {
        if(o1.getStudentType().equals(o2.getStudentType())) {
            if(o1.getArrivalTimeAtAdvisingCenter() - o2.getArrivalTimeAtAdvisingCenter() > 0)
                return 1;
            else if(o1.getArrivalTimeAtAdvisingCenter() == o2.getArrivalTimeAtAdvisingCenter())
                return 0;
            else // o1.getArrivalTimeAtAdvisingCenter() - o2.getArrivalTimeAtAdvisingCenter() < 0
                return -1;
        }
        else {
            return o1.compareTo(o2);
        }
    }
}