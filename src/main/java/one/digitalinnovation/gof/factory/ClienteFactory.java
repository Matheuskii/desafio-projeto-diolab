package one.digitalinnovation.gof.factory;

import one.digitalinnovation.gof.model.Cliente;

public class ClienteFactory {
    public static Cliente criarClientePadrao(String nome) {
        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        return cliente;
    }
}