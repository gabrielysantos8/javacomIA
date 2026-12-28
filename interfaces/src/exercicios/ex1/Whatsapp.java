package exercicios.ex1;

public record Whatsapp(String msg) implements Message {
    @Override
    public String getMessage() {
        return msg;
    }
}
