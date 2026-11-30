public class EvenNumberCounter {

    public static int countEven(int[] numbers) {
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] numbers = {2, 5, 8};

        int result = countEven(numbers);

        System.out.println("So luong so chan: " + result);
    }
}
