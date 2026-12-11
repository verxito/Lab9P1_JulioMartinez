package lab9p1_juliomartinez;
public class Cita {
    private String Nombre;
    private String NombreMascota;
    private int cantHoras;
    private double precio;
    
    public Cita(){
    }
    
    public Cita(String Nombre, String NombreMascotas, int cantHoras, double precio){
        this.Nombre = Nombre;
        this.NombreMascota = NombreMascota;
        this.cantHoras = cantHoras;
        this.precio = precio;
    }
    
    public String getNombre(){
       return Nombre;
    }
    
    public void setNombre(String nombre){
        this.Nombre = nombre;
    }
    
    public String getNombreMascota(){
       return NombreMascota;
    }
    
    public void setNombreMascota(String NombreMascota){
        this.NombreMascota = NombreMascota;
    }
    
    public int getCantHoras(){
       return cantHoras;
    }
    
    public void setNombre(int cantHoras){
        this.cantHoras = cantHoras;
    }
    
    public double getPrecio(){
       return precio;
    }
    
    public void setPrecio(double precio){
        this.precio = precio;
    }
    
    @Override
    public String toString(){
        return "Nombre: " + this.Nombre + " \n Mascota: " + this.NombreMascota + " \n Horas reservadas: " + this.cantHoras + " \n Precio: "+ this.precio;
    }
}
