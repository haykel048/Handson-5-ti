import java.util.Arrays;

public class MethodsAdvancedPractice {

    // Static variable untuk demonstrasi
    private static int counter = 0;

    // Instance variable untuk demonstrasi
    private String instanceName;
         * PRAKTIK HANDS-ON: Methods Advanced
         */

    // Constructor
    public MethodsAdvancedPractice(String name) {
        this.instanceName = name;
        counter++;
    }

    public static void main(String[] args) {
        /*

        // ===== METHOD SIGNATURE DAN DECLARATION =====
        System.out.println("=== METHOD SIGNATURE DAN DECLARATION ===");
        System.out.println(calculate(5, 10));
        System.out.println(calculate(2.5, 3.5));
        System.out.println(calculate(1, 2, 3));
        System.out.println(calculate("Hello ", "World"));

        // ===== METHOD OVERLOADING =====
        System.out.println("\n=== METHOD OVERLOADING ===");
        print(123);
        print(3.14);
        print("Overloading in action");
        print(new int[]{1, 2, 3, 4});

        // ===== STATIC VS INSTANCE METHODS =====
        System.out.println("\n=== STATIC VS INSTANCE METHODS ===");
        incrementCounter();
        System.out.println("Counter = " + getCounter());

        MethodsAdvancedPractice obj = new MethodsAdvancedPractice("Objek1");
        obj.displayInfo();

        // ===== PASS BY VALUE - PRIMITIVES =====
        System.out.println("\n=== PASS BY VALUE - PRIMITIVES ===");
        int originalNumber = 10;
        modifyPrimitive(originalNumber);
        System.out.println("Original after call: " + originalNumber);

        // ===== PASS BY VALUE OF REFERENCE - OBJECTS =====
        System.out.println("\n=== PASS BY VALUE OF REFERENCE - OBJECTS ===");
        int[] originalArray = {1, 2, 3, 4, 5};
        System.out.println("Before modify: " + Arrays.toString(originalArray));
        modifyArray(originalArray);
        System.out.println("After modify: " + Arrays.toString(originalArray));

        int[] anotherArray = {10, 20, 30};
        System.out.println("Before reassign: " + Arrays.toString(anotherArray));
        reassignArray(anotherArray);
        System.out.println("After reassign: " + Arrays.toString(anotherArray));

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Sorted copy: " + Arrays.toString(sortArrayCopy(numbers)));
        System.out.println("Stats [min, max, avg]: " + Arrays.toString(getArrayStats(numbers)));
        System.out.println("Merged arrays: " + Arrays.toString(mergeArrays(numbers, anotherArray)));

        // ===== VARIABLE ARGUMENTS (VARARGS) =====
        System.out.println("\n=== VARIABLE ARGUMENTS (VARARGS) ===");
        System.out.println("Sum 1,2,3 = " + sum(1,2,3));
        printInfo("Values:", 10,20,30,40);

        // ===== METHOD CHAINING =====
        System.out.println("\n=== METHOD CHAINING ===");
        Calculator calc = new Calculator(5);
        double result = calc.add(3).multiply(2).subtract(4).getResult();
        System.out.println("Calculator chaining result: " + result);

        // ===== RECURSIVE METHODS =====
        System.out.println("\n=== RECURSIVE METHODS ===");
        System.out.println("Factorial 5 = " + factorial(5));
        System.out.println("Fibonacci 7 = " + fibonacci(7));
        System.out.println("Binary search target=25 → index: " +
                binarySearchRecursive(sortArrayCopy(numbers), 25, 0, numbers.length-1));

        // ===== UTILITY STATIC METHODS =====
        System.out.println("\n=== UTILITY STATIC METHODS ===");
        System.out.println("Power 2^5 = " + MathUtils.power(2,5));
        System.out.println("Is 17 prime? " + MathUtils.isPrime(17));
        System.out.println("GCD(48,18) = " + MathUtils.gcd(48,18));
        System.out.println("Reverse 'level' = " + StringUtils.reverse("level"));
        System.out.println("Is 'level' palindrome? " + StringUtils.isPalindrome("level"));
        System.out.println("Word count: " + StringUtils.countWords("Halo nama saya Winaldi"));
        System.out.println("Arrays equal? " + ArrayUtils.areEqual(new int[]{1,2,3}, new int[]{1,2,3}));
    }

    // ===== METHOD OVERLOADING EXAMPLES =====
    public static int calculate(int a, int b) { return a + b; }
    public static double calculate(double a, double b) { return a + b; }
    public static int calculate(int a, int b, int c) { return a + b + c; }
    public static String calculate(String a, String b) { return a + b; }

    public static void print(int value) { System.out.println("Integer: " + value); }
    public static void print(double value) { System.out.println("Double: " + value); }
    public static void print(String value) { System.out.println("String: " + value); }
    public static void print(int[] array) { System.out.println("Array: " + Arrays.toString(array)); }

    // ===== STATIC VS INSTANCE METHODS =====
    public static int getCounter() { return counter; }
    public static void incrementCounter() { counter++; }
    public String getInstanceName() { return instanceName; }
    public void setInstanceName(String name) { this.instanceName = name; }
    public void displayInfo() {
        System.out.println("Instance: " + instanceName + ", Counter: " + counter);
    }

    // ===== PASS BY VALUE =====
    public static void modifyPrimitive(int number) {
        number += 10;
        System.out.println("Inside modifyPrimitive: " + number);
    }
    public static void modifyArray(int[] array) {
        array[0] = 999;
    }
    public static void reassignArray(int[] array) {
        array = new int[]{100,200,300};
    }

    // ===== ARRAY METHODS =====
    public static int[] sortArrayCopy(int[] original) {
        int[] copy = Arrays.copyOf(original, original.length);
        Arrays.sort(copy);
        return copy;
    }
    public static double[] getArrayStats(int[] array) {
        int min = Arrays.stream(array).min().getAsInt();
        int max = Arrays.stream(array).max().getAsInt();
        double avg = Arrays.stream(array).average().getAsDouble();
        return new double[]{min, max, avg};
    }
    public static int[] mergeArrays(int[] array1, int[] array2) {
        int[] merged = new int[array1.length + array2.length];
        System.arraycopy(array1,0,merged,0,array1.length);
        System.arraycopy(array2,0,merged,array1.length,array2.length);
        return merged;
    }

    // ===== VARARGS =====
    public static int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) total += n;
        return total;
    }
    public static void printInfo(String title, int... values) {
        System.out.println(title + " " + Arrays.toString(values));
    }

    // ===== RECURSION =====
    public static long factorial(int n) {
        if (n<=1) return 1;
        return n * factorial(n-1);
    }
    public static int fibonacci(int n) {
        if (n<=1) return n;
        return fibonacci(n-1)+fibonacci(n-2);
    }
    public static int binarySearchRecursive(int[] array, int target, int left, int right) {
        if (left>right) return -1;
        int mid=(left+right)/2;
        if (array[mid]==target) return mid;
        else if (array[mid]>target) return binarySearchRecursive(array,target,left,mid-1);
        else return binarySearchRecursive(array,target,mid+1,right);
    }

    // ===== UTILITIES =====
    public static class MathUtils {
        public static double power(double base, int exponent) {
            return Math.pow(base, exponent);
        }
        public static boolean isPrime(int number) {
            if (number<=1) return false;
            for (int i=2; i<=Math.sqrt(number); i++)
                if (number%i==0) return false;
            return true;
        }
        public static int gcd(int a, int b) {
            return b==0 ? a : gcd(b, a%b);
        }
    }

    public static class StringUtils {
        public static String reverse(String str) {
            return new StringBuilder(str).reverse().toString();
        }
        public static boolean isPalindrome(String str) {
            return str.equals(reverse(str));
        }
        public static int countWords(String str) {
            return str.trim().split("\\s+").length;
        }
    }

    public static class ArrayUtils {
        public static void printMatrix(int[][] matrix) {
            for (int[] row : matrix)
                System.out.println(Arrays.toString(row));
        }
        public static int[] findDuplicates(int[] array) {
            return Arrays.stream(array)
                    .distinct()
                    .filter(x -> Arrays.stream(array).filter(y -> y==x).count()>1)
                    .toArray();
        }
        public static boolean areEqual(int[] array1, int[] array2) {
            return Arrays.equals(array1,array2);
        }
    }

    // ===== CHAINING =====
    public static class Calculator {
        private double value;
        public Calculator(double initial) { this.value = initial; }
        public Calculator add(double n) { this.value += n; return this; }
        public Calculator multiply(double n) { this.value *= n; return this; }
        public Calculator subtract(double n) { this.value -= n; return this; }
        public double getResult() { return value; }
    }
}
