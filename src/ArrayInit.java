public class ArrayInit {
    public static void main(String[] args) {
        // Determine array size from command-line argument or use default
        int arraySize;

        if (args.length > 0) {
            arraySize = Integer.parseInt(args[0]);
        } else {
            arraySize = 10; // default size
        }

        // Create and initialize array
        int[] array = new int[arraySize];

        // Display header
        System.out.println("Index\tValue");

        // Display array elements (all initialized to 0 by default)
        for (int i = 0; i < array.length; i++) {
            System.out.println(i + "\t" + array[i]);
        }
    }
}