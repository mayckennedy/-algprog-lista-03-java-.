import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Double a, b, c;
        Double delta, x1, x2;    
        System.out.println("Quer resolver uma equacao de qual grau?");
        

        System.out.println("Digite o coeficiente a:");
        a = sc.nextDouble();
        System.out.println("Digite o coeficiente b:");
        b = sc.nextDouble();
        System.out.println("Digite o coeficiente c:");
        c = sc.nextDouble();
        // a) a = 0 e b = 0 e c!=0
        if (a== 0 && b == 0 && c != 0){
            System.out.println("Coeficientes informados incorretamentes.");
                    }
        // b) Equação do primeiro grau
        else if (a == 0 && b !=0) {
            double raiz = -b/ a;
            System.out.println("Essa é uma equação do primeiro grau.");
            System.out.println("Raiz:" + raiz);}  
        else {
            // calculo do delta
            delta = (b * b) -(4 * a * c);
            // c) delta negativo
            if (delta <0) {
                System.out.println("Essa equação não possui raizes reais.");
            }
            // d) delta = 0
            else if (delta == 0) {
                x1 = (-b+ Math.sqrt(delta) / (2 * a));
                System.out.println("Essa função possui duas raizes reais iguais.");
                System.out.println("Raiz" + x1);
            }
            // delta > 0
            else { 
                x1 = (-b + Math.sqrt(delta)) / (2 * a);
                x2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println("Esta equação possue duas raizes reais  diferentes.");
                System.out.println("Raiz 1:" + x1);
                System.out.println("Raiz 2:" + x2);

            }
            sc.close();
        }        

        

        
        



    }
    
}
