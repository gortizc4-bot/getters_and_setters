package getters_setters;

public class Contacto {
	private String nombre, telefono, email;

    public void setNombre(String n){nombre=n;}

    public void setTelefono(String t){
        if(t.length()==8) telefono=t;
    }

    public void setEmail(String e){
        if(e.contains("@")) email=e;
    }

    public void mostrarContacto(){
        System.out.println(nombre+" - "+telefono+" - "+email);
    }

}
