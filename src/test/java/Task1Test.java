import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task1Test {
    @Test void highScoreExceeds()      { assertEquals("Exceeds", BuggyProgram.getGrade(95)); }
    @Test void ninetyIsExceeds()       { assertEquals("Exceeds", BuggyProgram.getGrade(90)); }
    @Test void midScoreMeets()         { assertEquals("Meets", BuggyProgram.getGrade(85)); }
    @Test void eightyIsMeets()         { assertEquals("Meets", BuggyProgram.getGrade(80)); }
    @Test void eightyNineIsMeets()     { assertEquals("Meets", BuggyProgram.getGrade(89)); }
    @Test void lowScoreDoesNotMeet()   { assertEquals("Does Not Meet", BuggyProgram.getGrade(79)); }
    @Test void zeroDoesNotMeet()       { assertEquals("Does Not Meet", BuggyProgram.getGrade(0)); }
}
