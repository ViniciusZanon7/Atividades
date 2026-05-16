package CasosExceptions;
import java.util.InputMismatchException;
import java.util.Scanner;

public class testeExceptions {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

            try {
                System.out.println("Digite sua idade (Apenas números)");
                int idade = scanner.nextInt();
                System.out.println("Sua idade é: " + idade);
            
            } catch (InputMismatchException e) {
                System.out.println("Idade inválida. Por favor, digite apenas números.");
            }finally {
                scanner.close();
            }
    }
}