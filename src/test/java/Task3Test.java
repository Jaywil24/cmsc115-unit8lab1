import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task3Test {
    @Test void oneToFive()      { assertEquals(15, BuggyProgram.sumRange(1, 5)); }
    @Test void singleNumber()   { assertEquals(7, BuggyProgram.sumRange(7, 7)); }
    @Test void zeroToTen()      { assertEquals(55, BuggyProgram.sumRange(0, 10)); }
    @Test void negativeRange()  { assertEquals(0, BuggyProgram.sumRange(-3, 3)); }
    @Test void reverseOrder()   { assertEquals(15, BuggyProgram.sumRange(5, 1)); }
}
