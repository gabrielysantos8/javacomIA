package exercicios.ex1;

public record RedesSociais(String msg) implements Message {
    @Override
    public String getMessage() {
        return msg;
    }
}
