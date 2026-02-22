import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        menu();
    }
    public static void menu() {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\nmenu");
            System.out.println("1. add");
            System.out.println("2. subtract");
            System.out.println("3. multiply");
            System.out.println("4. exit");
            System.out.print("input which number: ");
            choice = scanner.nextInt();
            if (choice >= 1 && choice <= 3) {
                System.out.print("input first number: ");
                double a = scanner.nextDouble();
                System.out.print("input second number: ");
                double b = scanner.nextDouble();
                double result = 0;
                switch (choice) {
                    case 1:
                        result = add(a, b);
                        break;
                    case 2:
                        result = subtract(a, b);
                        break;
                    case 3:
                        result = multiply(a, b);
                        break;
                }
                System.out.println("answer: " + result);
            } else if (choice == 4) {
                System.out.println("bye");
            } else {
                System.out.println("try again");
            }
        } while (choice != 4);
        scanner.close();
    }
    public static double add(double x, double y) {
        return x + y;
    }
    public static double subtract(double x, double y) {
        return x - y;
    }
    public static double multiply(double x, double y) {
        return x * y;
    }}