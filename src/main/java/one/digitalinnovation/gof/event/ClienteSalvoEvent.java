package one.digitalinnovation.gof.event;

public class ClienteSalvoEvent {
    private final String nomeCliente;

    public ClienteSalvoEvent(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }
    public String getNomeCliente() { return nomeCliente; }
}