import java.util.Scanner;

public class LastElement {
    
    public static int findLastElement(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array is null or empty");
        }
        return arr[arr.length - 1];
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        try {
            System.out.print("Enter the size of the array: ");
            int size = sc.nextInt();
            
            if (size <= 0) {
                System.out.println("Array size must be positive!");
                return;
            }
            
            int[] arr = new int[size];
            System.out.println("Enter " + size + " elements:");
            
            for (int i = 0; i < size; i++) {
                System.out.print("Element " + (i + 1) + ": ");
                arr[i] = sc.nextInt();
            }
            
            System.out.print("\nYour array: [");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i]);
                if (i < arr.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
            
            int lastElement = findLastElement(arr);
            System.out.println("\nLast element of the array: " + lastElement);
            
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input! Please enter integers only.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}