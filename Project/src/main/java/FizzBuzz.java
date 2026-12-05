public class FizzBuzz {
    public String fizzBuzz(int number) {
        if (number % 15 == 0) {
            return "FizzBuzz";
        }
        return String.valueOf(number);
    }
}
