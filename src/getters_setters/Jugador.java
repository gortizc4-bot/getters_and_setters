package getters_setters;

public class Jugador {
	private String nombre;
    private int puntajeActual;
    private int puntajeMaximo;

   
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    
    public String getNombre() {
        return nombre;
    }

    public int getPuntajeActual() {
        return puntajeActual;
    }

    public int getPuntajeMaximo() {
        return puntajeMaximo;
    }

    
    public void actualizarPuntaje(int nuevoPuntaje) {
        if (nuevoPuntaje >= 0) {
            puntajeActual = nuevoPuntaje;

            if (nuevoPuntaje > puntajeMaximo) {
                puntajeMaximo = nuevoPuntaje;
            }
        } else {
            System.out.println("Puntaje inválido");
        }
    }


}
