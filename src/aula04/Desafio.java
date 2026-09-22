package aula04;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.InputMismatchException;
import java.util.Scanner;

import static aula04.ConsultaCEP.consultarCEP;
import static aula04.GeradorDeArquivo.salvaJSON;

public class Desafio {
    static void main() {
        int cep;
        String check = "";

        Scanner scanner = new Scanner(System.in);

        while (!check.equalsIgnoreCase("sair")) {
            System.out.println("\nConsulta de CEP!");
            System.out.println("Favor informar o numero do CEP para checar");

            try {
                cep = scanner.nextInt();
                scanner.nextLine();
                System.out.println("\nCEP informado: " + cep);

                Endereco endereco = consultarCEP(cep);
                System.out.println(endereco);

                salvaJSON(endereco);

                System.out.println("\nPara sair escreva 'sair' (ou pressione Enter para continuar):");
                check = scanner.nextLine();


            } catch (InputMismatchException e) {
                System.out.println("\nErro: O CEP deve conter apenas números!");
                scanner.nextLine();
            } catch (URISyntaxException | IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
