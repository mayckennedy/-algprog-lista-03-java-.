import java.util.Random;
import java.util.Scanner;

public class Exercicio06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int num1, num2, menor, maior, sorteado;

        System.out.println("Digite o primeiro numero inteiro:");
        num1 = sc.nextInt();
        System.out.println("Digite o segundo numero inteiro:");
        num2 = sc.nextInt();

        // Determinar menor e maior
        if (num1 > num2){
            menor = num2;
            maior = num1;
        } else {
            menor = num1;
            maior = num2;
        }
        // Sorteio entre menor e maior (inclusive)
        sorteado = random.nextInt(maior - menor + 1) + menor;

        System.out.println("numero sorteado:" + sorteado);

        // Verificar se é par ou impar
        if (sorteado % 2 ==0){
            System.out.println("O numero e par.");
        } else {
            System.out.println("O numero e impar.");
        }
        sc.close();


    }
}
