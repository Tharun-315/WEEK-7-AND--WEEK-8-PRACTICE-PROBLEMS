public class NumberChecker {

    // Count digits
    public static int countDigits(int num) {
        int count = 0;
        while (num > 0) {
            count++;
            num /= 10;
        }
        return count;
    }

    // Store digits in array
    public static int[] getDigits(int num) {
        int count = countDigits(num);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = num % 10;
            num /= 10;
        }
        return digits;
    }

    // Duck number (contains zero)
    public static boolean isDuck(int[] digits) {
        for (int d : digits) {
            if (d == 0) return true;
        }
        return false;
    }

    // Armstrong number
    public static boolean isArmstrong(int num, int[] digits) {
        int power = digits.length;
        int sum = 0;

        for (int d : digits) {
            sum += Math.pow(d, power);
        }

        return sum == num;
    }

    // Largest & second largest
    public static void largest(int[] arr) {
        int max = Integer.MIN_VALUE, second = Integer.MIN_VALUE;

        for (int x : arr) {
            if (x > max) {
                second = max;
                max = x;
            } else if (x > second && x != max) {
                second = x;
            }
        }

        System.out.println("Largest = " + max);
        System.out.println("Second Largest = " + second);
    }

    // Smallest & second smallest
    public static void smallest(int[] arr) {
        int min = Integer.MAX_VALUE, second = Integer.MAX_VALUE;

        for (int x : arr) {
            if (x < min) {
                second = min;
                min = x;
            } else if (x < second && x != min) {
                second = x;
            }
        }

        System.out.println("Smallest = " + min);
        System.out.println("Second Smallest = " + second);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        int[] digits = getDigits(num);

        System.out.println("Digit Count = " + countDigits(num));

        System.out.print("Digits: ");
        for (int d : digits) System.out.print(d + " ");

        System.out.println("\nDuck Number = " + isDuck(digits));
        System.out.println("Armstrong Number = " + isArmstrong(num, digits));

        largest(digits);
        smallest(digits);
    }
}