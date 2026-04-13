package ude.edu.pa2.api.deber;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class BancaService {

    @Inject
    private NotificadorSMS notificadorSMS;

    public void realizarTransferencia(Transferencia transferencia){
        System.out.println("Procesando trnasferencia ");
        System.out.println("cuenta Origen: "+ transferencia.getCuentaOrigen());
        System.out.println("Cuenta Destino: "+transferencia.getCuentaDestino());
        System.out.println("Vlidando cuentas...");
         System.out.println("Restando saldo...");

         notificadorSMS.enviarNotificacion(transferencia.getTelefonoCliente(), "Transferencia se realizo con éxito");
    }

    public void validar(Transferencia transferencia){
        System.out.println("Validando saldo...");
        if(transferencia.getSaldo() >0){
            if(transferencia.getSaldo()>= transferencia.getMonto()){
                this.realizarTransferencia(transferencia);
            }else{
                System.out.println("fondo insuficiente");
            }
        }else{
            System.out.println("fondo insuficiente");
        }
    }



}
