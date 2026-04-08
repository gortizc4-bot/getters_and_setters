package getters_setters;

public class Curso {
	 private double n1, n2, n3;

	    public void setNota1(double n) { if (n>=0 && n<=100) n1=n; }
	    public void setNota2(double n) { if (n>=0 && n<=100) n2=n; }
	    public void setNota3(double n) { if (n>=0 && n<=100) n3=n; }

	    public double promedio() {
	        return (n1+n2+n3)/3;
	    }

	    public String estado() {
	        return promedio()>=61 ? "Aprobado":"Reprobado";
	    }
	}


