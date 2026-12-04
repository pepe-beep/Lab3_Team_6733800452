import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzNormalTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void input1_returns1() {
        assertEquals("1", fb.fizzBuzz(1));
    }
}
