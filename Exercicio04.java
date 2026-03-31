import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       
       double pi = 3.141592;
            
       System.out.println("Digite o codigo da operação (1, 2 ou 3): ");
       int opcao = sc.nextInt();
       
       System.out.println(" digite o raio:");
       double r = sc.nextDouble();
       switch (opcao) {
        case 1:
            double perimetro = 2 * pi * r;
            System.out.println("Perimetro do circuolo" + perimetro);
            break;
        case 2:
            double area = pi * Math.pow(r, 2);
            System.out.println("Area do circulo:" + area);
            break;
        case 3:
            double volume = (4 / 3) * pi * Math.pow(r, 3);
            System.out.println("Volume da esfera:" + volume);
            break;
            
        default:
            System.out.println("Erro: codigo de operação invalido.");

       }
       sc.close();


       
    }
    

}
