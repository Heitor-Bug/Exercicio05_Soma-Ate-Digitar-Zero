// Nome: Heitor Afonso Vieira de Almeida
// Matrícula: 1261947346


import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        int numeroDigitado = 1, soma = 0;
        
        while (numeroDigitado != 0) {
            System.out.println("Digite um número (0 para encerrar): ");
            numeroDigitado = leia.nextInt();
            soma = soma + numeroDigitado;
        }
        System.out.println("Soma total: " + soma);
    }
}
