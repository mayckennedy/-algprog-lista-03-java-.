import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double num1, num2, resultado;
        char operador;

        System.out.println("Digite o primeiro numero:");
        num1 = sc.nextDouble();

        System.out.println("Digite o segundo numero:");
        num2 = sc.nextDouble();

        System.out.println("Digite o operador (+, -, /, * ^)");
        operador = sc.next().charAt(0);
        
        switch (operador) {
            case '+':
                resultado = num1 + num2;
                System.out.println("resultado:" + resultado);                
                break;
            case '-': 
                resultado = num1 - num2;
                System.out.println("resultado:" + resultado);
                break;
            case '/':
                if ( num2 != 0){
                    resultado = num1 / num2;
                    System.out.println("resultado:" + resultado);

                }
                else{
                    System.out.println ("Erro: divisao por 0.");
                }              
                
                break;
            case '*':
                resultado = num1 * num2;
                System.out.println("resultado:" + resultado);
                break;
            case '^':
                resultado = Math.pow(num1, num2);
                System.out.println("resultado:" + resultado);
                break;

            default:
                System.out.println("Erro: simbolo da operação invalido");                    
        
            
        }
        sc.close();
    }
    
}
