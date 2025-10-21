import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int numero;
        String agencia;
        String nomeCliente;
        double saldo;

        Scanner input = new Scanner(System.in);

        System.out.println("Digite seu nome: ");
        nomeCliente = input.nextLine();

        System.out.println("Digite seu agencia: ");
        agencia = input.nextLine();

        System.out.println("Digite sua conta: ");
        numero = input.nextInt();

        System.out.println("Digite seu saldo: ");
        saldo = input.nextDouble();

        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é " +
                agencia + ", conta " + numero + " e seu saldo " + saldo + " já está disponível para saque.");

    }
}