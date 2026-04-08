package getters_setters;

public class Main {

	public static void main(String[] args) {
		
		//PERSONA ENCAPSULADA #1
		Persona p = new Persona();
        p.setNombre("Giselle");
        p.setEdad(19);
        System.out.println(p.getNombre() + " - " + p.getEdad());

        System.out.println("-----");
        
        //PRODUCTO CON VALIDACIONES #2
        Producto prod = new Producto();
        prod.setCodigo("005");
        prod.setNombre("Smartwatch");
        prod.setPrecio(3000);
        prod.setStock(10);

        System.out.println("Producto: " + prod.getNombre());
        System.out.println("Precio: " + prod.getPrecio());
        System.out.println("Stock: " + prod.getStock());

        prod.vender(3);
        System.out.println("Stock actual: " + prod.getStock());

        System.out.println("-----");
        
        //CUENTA CON PIN 
        CuentaBancaria cuenta = new CuentaBancaria("GISELLE", 2500, 3210);

        System.out.println("Titular: " + cuenta.getTitular());
        System.out.println("Saldo: " + cuenta.getSaldo());

        cuenta.retirar(350, 3210);
        cuenta.retirar(50, 3210);

        System.out.println("Saldo actual: " + cuenta.getSaldo());

        System.out.println("-----");
        
        //CURSO Y CALIFICACIONES
        Curso curso = new Curso();
        curso.setNota1(90);
        curso.setNota2(80);
        curso.setNota3(70);
        System.out.println("Promedio: " + curso.promedio());
        System.out.println("Estado: " + curso.estado());

        System.out.println("-----");
         
        //ESTUDIANTE Y BECA 
        Estudiante e = new Estudiante();
        e.setPromedio(80);
        System.out.println("¿Becado? " + e.esBecado());

        System.out.println("-----");
        
        //TERMOMETRO INTELIGENTE
        Termometro t = new Termometro();
        t.setCelsius(15);
        System.out.println("Fahrenheit: " + t.getFahrenheit());

        System.out.println("-----");
        
         //RELOJ CON FORMATO
        Reloj r = new Reloj();
        r.setHora(6);
        r.setMinuto(15);
        r.setSegundo(55);
        System.out.println("Hora: " + r.mostrarHora());

        System.out.println("-----");
        
        //CONTACTO CON TELEFONO
        Contacto con = new Contacto();
        con.setNombre("Giselle");
        con.setTelefono("57313326");
        con.setEmail("gigi123@gmail.com");
        con.mostrarContacto();

        System.out.println("-----");
        
        //JUEGO CON PUNTAJE MAXIMO
        Jugador jugador = new Jugador();
        jugador.setNombre("GIGI");

        jugador.actualizarPuntaje(70);
        jugador.actualizarPuntaje(40);

        System.out.println("Jugador: " + jugador.getNombre());
        System.out.println("Puntaje actual: " + jugador.getPuntajeActual());
        System.out.println("Puntaje máximo: " + jugador.getPuntajeMaximo());
        
        System.out.println("-----");
        
        //FACTURA CON TOTAL
        Factura f = new Factura();
        f.setCantidad(30);
        f.setPrecioUnitario(15);
        f.mostrarFactura();
	}
}