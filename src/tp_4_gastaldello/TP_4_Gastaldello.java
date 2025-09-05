package tp_4_gastaldello;

/**
 *
 * @author Kevin Gastaldello
 * 
 * Crear una clase de prueba con método main que:
    ○ Instancie varios objetos usando ambos constructores.
    ○ Aplique los métodos actualizarSalario() sobre distintos
    empleados.
    ○ Imprima la información de cada empleado con toString().
    ○ Muestre el total de empleados creados con
    mostrarTotalEmpleados().
 */
public class TP_4_Gastaldello {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // creo empleados usando ambos contrucotres
        Empleado empleado1 = new Empleado(1, "Kevin Gastaldello", "TopLanner", 2000.0);
        Empleado empleado2 = new Empleado("Andres Torres", "Jungler");
        Empleado empleado3 = new Empleado("Mia Martinez", "ADC");
        Empleado empleado4 = new Empleado("Diego De La Vega", "MidLanner");
        
        // muestro info incial de ambos empleados
        System.out.println(empleado1);
        System.out.println(empleado2);
        System.out.println(empleado3);
        System.out.println(empleado4);
        
        // actualizo los salarios usando ambos metodos
        empleado1.actualizarSalario(10.0); // en este uso porcentaje del %10
        empleado2.actualizarSalario(600); // en este otro uso una cantidad fija
        empleado3.actualizarSalario(0.0); // porcentaje 
        empleado4.actualizarSalario(10000); // cantidad fija
        
        // muestro info actualizada
        System.out.println(empleado1);
        System.out.println(empleado2);
        System.out.println(empleado3);
        System.out.println(empleado4);
        
        // fuerzo error para probar validaciones en setters
        empleado1.setSalario(-10.0);
        empleado2.setNombre("");
        empleado3.setPuesto("");
        empleado4.setId(-2);
        
        // muestro info actualizada
        System.out.println(empleado1);
        System.out.println(empleado2);
        System.out.println(empleado3);
        System.out.println(empleado4);
        
        //muestro el total de empleados creados
        System.out.println("\nTotal de empleados: " +Empleado.mostrarTotalEmpleados());
    }

}
