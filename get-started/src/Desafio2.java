import java.util.Scanner;

    public class Desafio2 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            String codigoInformado = scanner.nextLine();
            String codigoEsperado = scanner.nextLine();

            // Compare os dois textos exatamente como foram lidos.
            // Se forem identicos, exiba "ACESSO LIBERADO"; caso contrario, "ACESSO NEGADO".
            // TODO: imprima o resultado da validacao em uma unica linha.

            Boolean acesso = false;
            if (codigoEsperado.equals(codigoInformado)){
                acesso = true;
            }
            System.out.println(acesso ? "ACESSO LIBERADO" : "ACESSO NEGADO");

            scanner.close();
        }
    }

