package exercicios.ex1;

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){

        int option = -1;
        Message message = null;
        while (true){
            System.out.println("Escolha para onde enviar mensagem");
            System.out.println("1 - SMS");
            System.out.println("2 - Email");
            System.out.println("3 - WhatsApp");
            System.out.println("4 - Redes Sociais");
            System.out.println("5 - Sair");
            option = scanner.nextInt();
            scanner.nextLine();
            if (option == 1) {
                message = messageSms();
            } else if (option == 2) {
                message = messageEmail();
            } else if (option == 3){
                message = messageWhatsapp();
            } else if (option == 4) {
                message = messageRedesSociais();
            } else if (option == 5){
                break;
            }else {
                System.out.println("Opção inválida");
                continue;
            }
            System.out.println("Sua mensagem: " + message.getMessage() + " - foi enviada!");

        }
    }

    private static Message messageSms(){
        System.out.println("Escreva a mensagem para SMS:");
        var msg = scanner.nextLine();
        return new Sms(msg);
    }

    private static Message messageEmail(){
        System.out.println("Escreva a mensagem para Email:");
        var msg = scanner.nextLine();
        return new Sms(msg);
    }


    private static Message messageWhatsapp(){
        System.out.println("Escreva a mensagem para WhatsApp:");
        var msg = scanner.nextLine();
        return new Sms(msg);
    }

    private static Message messageRedesSociais(){
        System.out.println("Escreva a mensagem para Redes Sociais:");
        var msg = scanner.nextLine();
        return new Sms(msg);
    }


}
