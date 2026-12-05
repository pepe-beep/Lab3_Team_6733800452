import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzFizzBuzzTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void input15_returnsFizzBuzz() {
        assertEquals("FizzBuzz", fb.fizzBuzz(15));
    }

    @Test
    void input30_returnsFizzBuzz() {
        assertEquals("FizzBuzz", fb.fizzBuzz(30));
    }

    @Test
    void input45_returnsFizzBuzz() {
        assertEquals("FizzBuzz", fb.fizzBuzz(45));
    }

    @Test
    void input90_returnsFizzBuzz() {
        assertEquals("FizzBuzz", fb.fizzBuzz(90));
    }
}
