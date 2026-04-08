package getters_setters;

public class Estudiante {
	 private double promedio;

	    public void setPromedio(double p) {
	        if (p>=0 && p<=100) promedio=p;
	    }

	    public boolean esBecado() {
	        return promedio>=85;
	    }
}
