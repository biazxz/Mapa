import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o numerador: ");
        int a = scanner.nextInt();
        System.out.println("Digite o denominador: ");
        int b = scanner.nextInt();

        try
        {
            int resultado = a/b;
        }catch (ArithmeticException c){
            System.out.println(c.getMessage());
        }catch(Exception c){
            System.out.println( c.getMessage());
        }
    }
}
