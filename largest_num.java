public class largest_num {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter the first number: ");
        int first = scanner.nextInt();
        System.out.print("Enter the second number: ");
        int second = scanner.nextInt();

        int largest;
        if (first > second) {
            largest = first;
        } else {
            largest = second;
        }
        System.out.println("Largest number: " + largest);
    }
}
