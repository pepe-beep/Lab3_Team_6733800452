import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzFizzTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void input3_returnsFizz() {
        assertEquals("Fizz", fb.fizzBuzz(3));
    }

        @Test
    void input6_returnsFizz() {
        assertEquals("Fizz", fb.fizzBuzz(6));
    }

    @Test
    void input9_returnsFizz() {
        assertEquals("Fizz", fb.fizzBuzz(9));
    }

    @Test
    void input99_returnsFizz() {
        assertEquals("Fizz", fb.fizzBuzz(99));
    }
}