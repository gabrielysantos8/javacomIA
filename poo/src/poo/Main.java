package poo;

public class Main {

    public static void main(String[] args){
        var female = new Person("Gaby");
        // female.setAge(18);
        female.incAge();
        var male = new Person("Lucas");
        // male.setAge(13);
        male.incAge();
        System.out.println("female name: " + female.getName() + " - age: " + female.getAge());
        System.out.println("male name: " + male.getName() + " - age: " + male.getAge());

    }
}