package net.salesianoslacuesta.pedido;

public class Pedido {
    private String codigo;
    private String cliente;
    private String producto;
    private boolean paraLlevar;

    public Pedido(String codigo, String cliente, String producto) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.producto = producto;
        this.paraLlevar = false; // Que por defecto no sea para llevar
    }

    // Getters
    public String getCodigo() {
        return codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public String getProducto() {
        return producto;
    }

    public boolean getParaLlevar() {
        return paraLlevar;
    }

    // Setters

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public void setParaLlevar(boolean paraLlevar) {
        this.paraLlevar = paraLlevar;
    }

    @Override
    public String toString() {
        return codigo + " -- " + cliente + " -- " + producto + " -- para llevar:" + paraLlevar;
    }

    @Override
    public boolean equals(Object object) {
    // Convertir object a Pedido 
    Pedido otroPedido = (Pedido) object; // otro es un pedido 
    
    if (codigo == (otroPedido.codigo)) { // Comparamos los códigos
        return true;
    } else {
        return false;
    }

    }
}
