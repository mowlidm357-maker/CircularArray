import java.util.Scanner;

    public class CircularArray {
        public static void main(String[] args) {

            Scanner input = new Scanner(System.in);

            // Array size
            System.out.print("Enter array size: ");
            int size = input.nextInt();

            int[] arr = new int[size];
            int count = 0; // number of elements currently stored
            int choice;

            do {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Add Element");
                System.out.println("2. Remove Element");
                System.out.println("3. Display Elements");
                System.out.println("4. Check Duplicates");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = input.nextInt();

                switch (choice) {

                    // ADD
                    case 1:
                        if (count < size) {
                            System.out.print("Enter element to add: ");
                            arr[count] = input.nextInt();
                            count++;
                            System.out.println("Element added successfully.");
                        } else {
                            System.out.println("Array is full!");
                        }
                        break;

                    // REMOVE
                    case 2:
                        System.out.print("Enter element to remove: ");
                        int remove = input.nextInt();
                        boolean found = false;

                        for (int i = 0; i < count; i++) {
                            if (arr[i] == remove) {
                                for (int j = i; j < count - 1; j++) {
                                    arr[j] = arr[j + 1];
                                }
                                count--;
                                found = true;
                                System.out.println("Element removed successfully.");
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("Element not found.");
                        }
                        break;

                    // DISPLAY
                    case 3:
                        if (count == 0) {
                            System.out.println("Array is empty.");
                        } else {
                            System.out.print("Array elements: ");
                            for (int i = 0; i < count; i++) {
                                System.out.print(arr[i] + " ");
                            }
                            System.out.println();
                        }
                        break;

                    // CHECK DUPLICATES
                    case 4:
                        boolean hasDuplicate = false;

                        for (int i = 0; i < count; i++) {
                            for (int j = i + 1; j < count; j++) {
                                if (arr[i] == arr[j]) {
                                    System.out.println("Duplicate found: " + arr[i]);
                                    hasDuplicate = true;
                                }
                            }
                        }

                        if (!hasDuplicate) {
                            System.out.println("No duplicate elements found.");
                        }
                        break;

                    case 5:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

    }

}
