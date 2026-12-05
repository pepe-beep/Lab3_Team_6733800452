import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzBuzzTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void input5_returnsBuzz() {
        assertEquals("Buzz", fb.fizzBuzz(5));
    }

    @Test
    void input10_returnsBuzz() {
        assertEquals("Buzz", fb.fizzBuzz(10));
    }

    @Test
    void input100_returnsBuzz() {
        assertEquals("Buzz", fb.fizzBuzz(100));
    }
}
