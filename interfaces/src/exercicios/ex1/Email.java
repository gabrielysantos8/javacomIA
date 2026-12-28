package exercicios.ex1;

public record Email(String msg) implements Message{
    @Override
    public String getMessage() {
        return msg;
    }
}
