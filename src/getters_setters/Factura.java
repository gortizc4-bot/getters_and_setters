package getters_setters;

public class Factura {
	private int cantidad;
    private double precio;

    public void setCantidad(int c){ if(c>0)cantidad=c; }
    public void setPrecioUnitario(double p){ if(p>0)precio=p; }

    public double calcularTotal(){
        return cantidad*precio;
    }

    public void mostrarFactura(){
        System.out.println("Total: "+calcularTotal());
    }

}
