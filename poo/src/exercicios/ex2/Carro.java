package exercicios.ex2;

public class Carro {

    // Quando o carro for criado ele deve começar desligado, em ponto morto e com sua velocidade em 0
    private boolean carroEstaLigado = false;
    private int velocidade = 0;
    private int marcha = 0;

    // Ligar o carro;
    public void ligarCarro(){
        carroEstaLigado = true;
    }

    // Desligar o carro;
    // O carro podera ser desligado se estiver em ponto morto (marcha 0) e sua velocidade em 0 km
    public boolean desligarCarro(){
        if (carroEstaLigado == true && velocidade == 0 && marcha == 0){
            carroEstaLigado = false;
            return true;
        } else {
            System.out.println("O carro precisa estar parado e em ponto morto.");
            return false;
        }
    }

    // O carro desligado não pode realizar nenhuma função;

    // Acelerar;
    // Quando o carro for acelerado ele deve incrementar 1km em sua velocidade (pode chegar no máximo a 120km);
    public boolean acelerar(){
        if (carroEstaLigado == true && marcha != 0){

            if (marcha == 1 && velocidade >= 0 && velocidade < 20) {
                velocidade += 1;
                return true;
            } else if (marcha == 2 && velocidade >= 21 && velocidade < 40) {
                velocidade += 1;
                return true;
            } else if (marcha == 3 && velocidade >= 41 && velocidade < 60) {
                velocidade += 1;
                return true;
            } else if (marcha == 4 && velocidade >= 61 && velocidade < 80) {
                velocidade += 1;
                return true;
            } else if (marcha == 5 && velocidade >= 81 && velocidade < 100) {
                velocidade += 1;
                return true;
            } else if (marcha == 6 && velocidade >= 101 && velocidade < 120) {
                velocidade += 1;
                return true;
            } else {
                System.out.println("O carro não pode acelerar, troque de marcha.");
                return false;
            }

        } else {
            System.out.println("Ligue o carro e engate uma marcha para realizar a operação.");
            return false;
        }
    }

    // diminuir velocidade;
    // Quando diminuir a velocidade do carro ele deve decrementar 1 km de sua velocidade (pode chegar no minimo a 0km);
    public boolean diminuirVelocidade(){
        if (carroEstaLigado == true){

            if (velocidade > 0) {

                if (marcha == 1 && velocidade > 0) {
                    velocidade -= 1;
                    return true;
                } else if (marcha == 2 && velocidade > 21) {
                    velocidade -= 1;
                    return true;
                } else if (marcha == 3 && velocidade > 41) {
                    velocidade -= 1;
                    return true;
                } else if (marcha == 4 && velocidade > 61) {
                    velocidade -= 1;
                    return true;
                } else if (marcha == 5 && velocidade > 81) {
                    velocidade -= 1;
                    return true;
                } else if (marcha == 6 && velocidade > 101) {
                    velocidade -= 1;
                    return true;
                } else {
                    System.out.println("Diminua a marcha antes de reduzir mais a velocidade.");
                    return false;
                }

            } else {
                System.out.println("O carro já está parado.");
                return false;
            }

        } else {
            System.out.println("Ligue o carro para realizar a operação.");
            return false;
        }
    }

    // virar para esquerda/direita
    // O carro só pode virar para esquerda/direita se sua velocidade for de no mínimi 1km e no máximo 40km;
    public void virarCarro(){
        if (carroEstaLigado == true){

            if (velocidade >= 1 && velocidade <= 40){
                System.out.println("Você virou o carro.");
            } else {
                System.out.println("O carro não pode virar, diminua a velocidade.");
            }

        } else {
            System.out.println("Ligue o carro para realizar a operação.");
        }
    }

    // verificar velocidade;
    public int verificarVelocidade(){
        return velocidade;
    }

    // trocar a marcha
    // o carro deve possuir 6 marchas, não deve ser permitido pular uma marcha no carro;
    public boolean aumentarMarcha() {
        if (carroEstaLigado == true) {

            if (marcha < 6) {

                if (marcha == 0 && velocidade == 0) {
                    marcha++;
                    return true;
                } else if (marcha == 1 && velocidade == 20) {
                    marcha++;
                    return true;
                } else if (marcha == 2 && velocidade == 40) {
                    marcha++;
                    return true;
                } else if (marcha == 3 && velocidade == 60) {
                    marcha++;
                    return true;
                } else if (marcha == 4 && velocidade == 80) {
                    marcha++;
                    return true;
                } else if (marcha == 5 && velocidade == 100) {
                    marcha++;
                    return true;
                }

            }

            System.out.println("Não é possível aumentar a marcha nessa velocidade.");
            return false;

        } else {
            System.out.println("Ligue o carro para realizar a operação");
            return false;
        }
    }

    public boolean diminuirMarcha() {
        if (carroEstaLigado == true) {

            if (marcha > 0) {

                if (marcha == 1 && velocidade == 0) {
                    marcha--;
                    return true;
                } else if (marcha == 2 && velocidade >= 0 && velocidade <= 20) {
                    marcha--;
                    return true;
                } else if (marcha == 3 && velocidade >= 21 && velocidade <= 40) {
                    marcha--;
                    return true;
                } else if (marcha == 4 && velocidade >= 41 && velocidade <= 60) {
                    marcha--;
                    return true;
                } else if (marcha == 5 && velocidade >= 61 && velocidade <= 80) {
                    marcha--;
                    return true;
                } else if (marcha == 6 && velocidade >= 81 && velocidade <= 100) {
                    marcha--;
                    return true;
                }

            }

            System.out.println("Não é possível diminuir a marcha nessa velocidade.");
            return false;

        } else {
            System.out.println("Ligue o carro para realizar a operação");
            return false;
        }
    }

}


// A velocidade do carro deve respeitar os seguintes limites para cada velocidade
// se estiver na 1ª marcha sua velocidade pode estar entre 0km e 20km
// se estiver na 2ª marcha sua velocidade pode estar entre 21km e 40km
// se estiver na 3ª marcha sua velocidade pode estar entre 41km e 60km
// se estiver na 4ª marcha sua velocidade pode estar entre 61km e 80km
// se estiver na 5ª marcha sua velocidade pode estar entre 81km e 100km
// se estiver na 6ª marcha sua velocidade pode estar entre 101km e 120km
