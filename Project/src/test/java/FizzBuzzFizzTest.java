import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzFizzTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void input3_returnsFizz() {
        assertEquals("Fizz", fb.fizzBuzz(3));
    }
}