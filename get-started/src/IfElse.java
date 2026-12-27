import java.util.Scanner;

public class IfElse {

    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Informe seu nome:");
        var name = scanner.next();
        System.out.println("Informe sua idade:");
        var age = scanner.nextInt();
        System.out.println("Você é emancipado? (s/n)");
        var isEmancipated = scanner.next().equalsIgnoreCase("s" );

        // if (age >= 18) System.out.printf("%s, você tem %s anos e pode dirigir! \n", name, age); // quando o cod tiver uma linha n precisa de chaves{}

        if ((age >= 18) || (age >= 16 && isEmancipated)){
            System.out.printf("%s, você pode dirigir! \n", name);
        } else {
            System.out.printf("%s, você não pode dirigir! \n", name);
        }
        System.out.println("Fim da execução");

        /* if (age >= 18){
            System.out.printf("%s, você tem %s anos e pode dirigir! \n", name, age);
        } else if (age >= 16 && isEmancipated ){
            System.out.printf("%s, apesar de você ter %s anos, você é emanciapado(a) e pode dirigir. \n", name, age);
        } else {
            System.out.printf("%s, você não pode dirigir! \n", name);
        }
        System.out.println("Fim da execução"); */

    }
}
