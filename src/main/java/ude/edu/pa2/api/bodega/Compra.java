package ude.edu.pa2.api.bodega;

public class Compra {

    private String cliente;
    private Double subTotal;
    private Double total;

    //constructor 
    public Compra() {
    }

    public Compra(String cliente, Double subtotal) {
        this.cliente = cliente;
        subTotal = subtotal;
    }

    //Setters y Getters

    
    public String getCliente() {
        return cliente;
    }
    
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
    public Double getSubtotal() {
        return subTotal;
    }
    public void setSubtotal(Double subtotal) {
        subTotal = subtotal;
    }
    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

}
