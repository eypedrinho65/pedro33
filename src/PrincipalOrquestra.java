import java.util.Scanner;

public class PrincipalOrquestra {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao;
        do {

            System.out.println("----Seja Bem vindo----");
            System.out.println("----Escolha o instrumento que você que tocar----");
            System.out.println("1- Violino");
            System.out.println("2 - Piano");
            System.out.println("3 - Bateria");
            System.out.println("4 - sair");

            opcao = scanner.nextInt();
            switch (opcao) {
                case 1:
                    Piano piano = new Piano();
                    piano.emtirSom();
                    System.out.println("----------------");
                    break;
                case 2:
                    Violao violino = new Violao();
                    violino.emtirSom();
                    System.out.println("----------------");
                    break;
                case 3:
                    Bateria bateria = new Bateria();
                    bateria.emtirSom();
                    System.out.println("----------------");
                    break;
                case 4:
                    System.out.println("sair");
                    break;


            }
        } while (opcao !=4);
        scanner.close();


    }
}