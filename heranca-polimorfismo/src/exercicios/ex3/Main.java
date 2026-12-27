package exercicios.ex3;

public class Main {

    public static void main(String[] args) {
        Clock brlclock = new BRLClock();
        brlclock.setSecond(19);
        brlclock.setMinute(34);
        brlclock.setHour(13);

        System.out.println(brlclock.getTime());

        System.out.println(new USClock().convert(brlclock).getTime());
    }

}
