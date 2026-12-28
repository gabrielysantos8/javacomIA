package exercicios.ex1;

public record Sms(String msg) implements Message{
    @Override
    public String getMessage() {
        return msg;
    }
}
