package exercicios.ex3;

public class Machine {

    private boolean clean = true;
    private int water = 30;
    private int shampoo = 10;
    private Pet pet;

    // Dar banho no pet;
    public void takeAShowerInPet(){
        if (this.pet == null){
            System.out.println("Maquína vazia! Coloque o pet para iniciar");
            return;
        }

        // Cada banho realizado irá consumir 10 litros de água e 2 litros de shampoo;
        this.water -= 10;
        this.shampoo -= 2;

        pet.setClean(true);
        System.out.println("O pet " + pet.getName() + " está limpo.");
    }

    // Abastecer com água e shampoo;
    // A máquina tem capacidade máxima de 30 litros de água e 10 litros de shampoo;
    // O abastecimento de água e shampoo deve permitir 2 litros por vez que for acionado;
    public void addWater(){
        if (water == 30){
            System.out.println("A capacidade máxima de água da má quina foi atingida.");
            return;
        }
        water = Math.min(water + 2, 30);
    }

    public void addShampoo(){
        if (shampoo == 10){
            System.out.println("A capacidade máxima de shampoo da máquina foi atingida.");
            return;
        }
        shampoo = Math.min(shampoo + 2, 10);
    }

    // verificar nivel de água e shampoo;
    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    // verificar se tem pet no banho;
    public boolean hasPet(){
        return pet != null;
    }

    // colocar pet na maquina;
    public void setPet(Pet pet) { // A maquina de banho deve permitir somente 1 pet por vez;
        if (!this.clean){
            System.out.println("A máquina está suja, limpe-a antes de usa-lá");
            return;
        }
        if (hasPet()){
            System.out.println("O pet " + this.pet.getName() + " está na máquina");
            return;
        }
        this.pet = pet;
        System.out.println("O pet " + pet.getName() + " foi colocado na máquina");
    }

    // retirar pet da máquina;
    // Se o pet for retirado da maquina sem estar limpo será necessário limpar a máquina para permitir a entrada de outro pet;
    public void removePet(){
        this.clean = this.pet.isClean();
        System.out.println("O pet " + this.pet.getName() + " foi retirado da máquina");
        this.pet = null;
    }

    // limpar maquina.
    // A limpeza da máquina ira consumir 3 litros de água e 1 litro de shampoo;
    public void washMachine(){
        this.water -= 3;
        this.shampoo -= 1;
        this.clean = true;
        System.out.println("A máquina está limpa");
    }
}
