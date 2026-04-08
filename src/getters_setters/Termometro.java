package getters_setters;

public class Termometro {
	 private double c;

	    public void setCelsius(double c) {
	        if (c >= -273.15) this.c = c;
	    }

	    public double getFahrenheit() {
	        return (c*9/5)+32;
	    }

}
