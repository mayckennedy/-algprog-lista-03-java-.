import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("digite o primeiro numero");
        int numero01 = sc.nextInt();

        System.out.println("Digite o segundo numero:");
        int numero02 = sc.nextInt();

        System.out.println("Digite o terceiro numero:");
        int numero03 = sc.nextInt();

        int media = (numero01 + numero02 + numero03)/ 3;
        System.out.println(" A media e:" + media);

        int maior = numero01;

        if (numero02 > maior){
            maior = numero02;
        }
        if ( numero03 > maior){
            maior = numero03;
        }
        System.out.print("O maior numero e:" + maior);
    }
    
}
