package getters_setters;

public class CuentaBancaria {
	 private String titular;
	    private double saldo;
	    private int pin;

	    // Constructor
	    public CuentaBancaria(String titular, double saldo, int pin) {
	        this.titular = titular;
	        this.saldo = saldo;
	        this.pin = pin;
	    }

	    // GETTERS
	    public String getTitular() {
	        return titular;
	    }

	    public double getSaldo() {
	        return saldo;
	    }

	    // MÉTODO RETIRAR
	    public void retirar(double monto, int pinIngresado) {
	        if (pinIngresado == pin) {
	            if (monto <= saldo) {
	                saldo -= monto;
	                System.out.println("Retiro exitoso");
	            } else {
	                System.out.println("Saldo insuficiente");
	            }
	        } else {
	            System.out.println("PIN incorrecto");
	        }
	    }
	

}
