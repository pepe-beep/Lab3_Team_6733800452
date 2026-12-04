import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzNormalTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void input1_returns1() {
        assertEquals("1", fb.fizzBuzz(1));
    }

    @Test
    void input2_returns2() {
        assertEquals("2", fb.fizzBuzz(2));
    }

    @Test
    void input4_returns4() {
        assertEquals("4", fb.fizzBuzz(4));
    }

    @Test
    void input7_returns7() {
        assertEquals("7", fb.fizzBuzz(7));
    }
}
