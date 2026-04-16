package ude.edu.pa2.api.bodega;

import io.quarkus.arc.Unremovable;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@Unremovable
@ApplicationScoped
public class PedidoService {


    //Di por constructor
    /* private NotificadorMail notificadorMail;


    @Inject
    public PedidoService(NotificadorMail notificadorMail) {
        this.notificadorMail = notificadorMail;
    }*/

/*
    //DI por atributo 
    @Inject 
    private NotificadorMail notificadorMail;
*/
/*
    //DI por setter metodo

    private NotificadorMail notificadorMail;

    @Inject
    public  void setNotificador(NotificadorMail notificadorMail) {
        this.notificadorMail = notificadorMail;
    }
*/
    @Inject
    private NotificadorSelector selector;


    public void registrar(Pedido pedido) {
        System.out.println("registrando pedido");
        System.out.println(" cliente: " + pedido.getCliente());
        System.out.println("Total " + pedido.getTotal());
        System.out.println("guardando en la base de datos");

        
       Notificador notificador = this.selector.seleccionar(pedido.getTotal());
       notificador.enviar(pedido.getDestino(), "su pedido ha sido registrado");


    }




}
