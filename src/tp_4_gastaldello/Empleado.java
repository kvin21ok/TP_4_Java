package tp_4_gastaldello;

/**
 *
 * @author Kevin Gastaldello
 */
public class Empleado {
    
    // atributos privados
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    private static int totalEmpleados = 0;
    
    // constructor 1: recibe todos los parametros
    public Empleado(int id, String nombre, String puesto, double salario){
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++; // esto aumenta con cada creacion de empleados
    }
    
    // contrucotr 2: recibe solo nombre y puesto
    public Empleado(String nombre, String puesto){
        this.id = totalEmpleados + 1; // genera un id automatico
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 1000.0; // salario asignado por defecto, lease "cobra la minima jajaja"
        totalEmpleados++;
    }
    
    // metodos sobrecargados para actualizarSalario
    public void actualizarSalario(double porcentaje){
        this.salario += this.salario * (porcentaje / 100);
    }
    
    public void actualizarSalario(int cantidadFija){
        this.salario += cantidadFija;
    }
    
    // getters y setters
    public int getId(){
        return id;
    }
    
    public void setId(int id){ // generalmente el id no se setea porque deberia ser unico y automatico pero estoy practicando
        if(id > 0){
            this.id = id;
        } else{
            System.out.println("El ID debe ser mayor que 0");
        }
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setNombre(String nombre){
        if (nombre != null && !nombre.trim().isEmpty()){
            this.nombre = nombre;
        } else {
            System.out.println("El nombre no puede quedar vacio");
        }
    }
    
    public String getPuesto(){
        return puesto;
    }
    
    public void setPuesto(String puesto){
        if (puesto != null && !puesto.trim().isEmpty()){
            this.puesto = puesto;
        } else {
            System.out.println("El puesto no puede quedar vacio");
        }        
    }
    
    public double getSalario(){
        return salario;
    }
    
    public void setSalario(double salario){
        if(salario >= 0){
            this.salario = salario;
        } else {
            System.out.println("El salario no puede ser negativo");
        }
    }
    
    // toString()
    @Override
    public String toString(){
        return"Empleado {" +
                "ID=" +id +
                ", Nombre='" +nombre +'\'' +
                ", Puesto='" +puesto + '\'' +
                ", Salario=$" +salario +
                '}';
    }
    
    // metodo estatico
    public static int mostrarTotalEmpleados(){
        return totalEmpleados;
    }
}
