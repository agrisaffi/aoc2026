import days.one.DayOne;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DayOneTest {

    public DayOne dayOne;

    @BeforeEach
    public void setUp() {
        dayOne = new DayOne("src/main/java/days/one/large.txt");
    }
    @Test
    public void testPartOne() {
        System.out.println("Answer is = " + dayOne.partOne());
    }
    
    @Test
    public void testPartTwo() {
        System.out.println("Answer is = " + dayOne.partTwo());
    }
}
