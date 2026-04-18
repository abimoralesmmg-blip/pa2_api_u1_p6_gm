package ude.edu.pa2.api.bodega;

import io.quarkus.arc.Unremovable;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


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
    private ComprobanteSelector comprobanteSelector;

    @Inject
    private NotificadorSelector selector;

    private PagoEstrategia pago;


    public void registrar(Pedido pedido, PagoEstrategia pago) {
        System.out.println("registrando pedido");
        System.out.println(" cliente: " + pedido.getCliente());
        System.out.println("Total " + pedido.getTotal());
        System.out.println("guardando en la base de datos");
        
        pago.realizar(pedido.getTotal());

        
       Notificador notificador = this.selector.seleccionar(pedido.getTotal());
       notificador.enviar(pedido.getDestino(), "su pedido ha sido registrado");
        
       // 3. Comprobante (Físico o PDF según el destino)
        Comprobante comprobante = comprobanteSelector.seleccionar(pedido.getDestino());
        comprobante.enviar(pedido.getDestino(), "Comprobante de venta por $" + pedido.getTotal());

    }




}
