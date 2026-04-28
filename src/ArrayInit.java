import java.util.Scanner;
public class ArrayInit {
    public static void main(String[] args) {
        // Determine array size from command-line argument or use default
        Scanner scanner = new Scanner(System.in);
        int arraySize;
        System.out.print("Enter size value: ");
        int num1 = scanner.nextInt();

        if (args.length>0){
            arraySize = Integer.parseInt(args[0]);
        }
        else {arraySize = num1;
        }

        int[] array = new int[arraySize];

        System.out.println("Index\tValue");


        for (int i = 0; i < array.length; i++) {
            System.out.println(i + "\t" + array[i]);
        }
    }
}