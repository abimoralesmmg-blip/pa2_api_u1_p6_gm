package ude.edu.pa2.api.deber;

public class Transferencia {
    private String cuentaOrigen;
    private String cuentaDestino;
    private int monto;
    private String telefonoCliente;
    private int saldo;

    

    public Transferencia(String cuentaOrigen, String cuentaDestino, int monto, String telefonoCliente, int saldo) {
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.monto = monto;
        this.telefonoCliente = telefonoCliente;
        this.saldo= saldo;
    }



    public String getCuentaOrigen() {
        return cuentaOrigen;
    }



    public void setCuentaOrigen(String cuentaOrigen) {
        this.cuentaOrigen = cuentaOrigen;
    }



    public String getCuentaDestino() {
        return cuentaDestino;
    }



    public void setCuentaDestino(String cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }



    public int getMonto() {
        return monto;
    }



    public void setMonto(int monto) {
        this.monto = monto;
    }



    public String getTelefonoCliente() {
        return telefonoCliente;
    }



    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }



    public int getSaldo() {
        return saldo;
    }



    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }


    


}
