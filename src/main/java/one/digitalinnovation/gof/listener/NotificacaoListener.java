package one.digitalinnovation.gof.listener;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import one.digitalinnovation.gof.event.ClienteSalvoEvent;
@Component
public class NotificacaoListener {

    @EventListener
    public void lidarComClienteSalvo(ClienteSalvoEvent event) {
        System.out.println("LOG: Enviando e-mail de boas-vindas para " + event.getNomeCliente());
    }
}