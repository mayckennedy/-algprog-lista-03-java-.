import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       System.out.print(" O caixa aceia apenas notas de R$50, R$20, R$10, R$05, R$02:");
       System.out.println("\nDigite o valor da compra:");
       int compra = sc.nextInt();

       System.out.println("Digite o valor pago:");
       int pago = sc.nextInt();

       if (pago < compra) {
        System.out.println(" Valor isuficiente para realizar a compra.");
           } else {
             int troco = pago - compra;
             System.out.println("Troco: R$" + troco);
             int n50 = troco / 50;
             troco = troco % 50;

             int n20 = troco / 20;
             troco = troco % 20;

             int n10 = troco / 10;
             troco = troco % 10;

             int n05 = troco / 05;
             troco = troco % 05;

             int n02 = troco / 02;
             troco = troco % 02;
             
             int n1 = troco;
             System.out.println("notas de R$50:" + n50);
             System.out.println("notas de R$20:" + n20);
             System.out.println("notas de R$10:" + n10);
             System.out.println("notas de R$05:" + n05);
             System.out.println("notas de R$02:" + n02);


    

           }
           sc.close();

        
    }
    
}
