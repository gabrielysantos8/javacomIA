import java.util.Scanner;

public class While {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var name = "";
        while (!name.equals("exit")){
            System.out.println("Informe um nome");
            name = scanner.next();
            System.out.println(name);
        }

        /*do {

        } while ();*/ // garante q o codigo seja executado pelo uma vez antes de verificar a condição
    }
}

