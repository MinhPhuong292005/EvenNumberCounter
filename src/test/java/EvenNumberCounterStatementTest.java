import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EvenNumberCounterStatementTest {

    @Test
    void countsEvenNumbersAndSkipsOddNumbers() {
        int[] numbers = {2, 5, 8};

        assertEquals(2, EvenNumberCounter.countEven(numbers));
    }
}
