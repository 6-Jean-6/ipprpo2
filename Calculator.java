public class Calculator {
    public static void main(String[] args) {
        int a = 20;
        int b = 4;
        
        System.out.println("First number: " + a);
        System.out.println("Second number: " + b);
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        
        if (b != 0) {
            System.out.println("Division: " + (a / b));
        } else {
            System.out.println("Cannot divide by zero!");
        }
    }
}