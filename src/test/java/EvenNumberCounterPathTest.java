import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.params.provider.Arguments.arguments;

class EvenNumberCounterPathTest {

    @ParameterizedTest
    @MethodSource("threeNumberParityPaths")
    void countsEvensForEveryThreeNumberParityPath(int[] numbers, int expectedCount) {
        assertEquals(expectedCount, EvenNumberCounter.countEven(numbers));
    }

    private static Stream<Arguments> threeNumberParityPaths() {
        return Stream.of(
                arguments(new int[]{2, 4, 6}, 3),
                arguments(new int[]{2, 4, 5}, 2),
                arguments(new int[]{2, 5, 6}, 2),
                arguments(new int[]{2, 5, 7}, 1),
                arguments(new int[]{3, 4, 6}, 2),
                arguments(new int[]{3, 4, 5}, 1),
                arguments(new int[]{3, 5, 6}, 1),
                arguments(new int[]{3, 5, 7}, 0)
        );
    }
}
