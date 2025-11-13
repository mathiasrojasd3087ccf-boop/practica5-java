import java.util.Scanner;
public class Division {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese dividendo: ");
            int a = sc.nextInt();
            System.out.print("Ingrese divisor: ");
            int b = sc.nextInt();
            System.out.println("Resultado: " + (a/b));
        } catch (ArithmeticException e) {
            System.out.println("Error: División entre cero no permitida.");
        } catch (Exception e) {
            System.out.println("Error: Entrada inválida.");
        } finally { sc.close(); }
    }
}
