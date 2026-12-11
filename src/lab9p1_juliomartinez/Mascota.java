package lab9p1_juliomartinez;
public class Mascota {
    private int edad;
    private double peso;
    private double altura;
    private String nombre;
    private String especie;
    
    public Mascota(){
    }
    
    public Mascota(int edad, double peso, double altura, String nombre, String especie){
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
        this.nombre = nombre;
        this.especie = especie;
    }
    
    public int getEdad(){
        return edad;
    }
    
    public void setEdad(int edad){
        this.edad = edad;
    }
    
    public double getPeso(){
        return peso;
    }
    
    public void setPeso(double peso){
        this.peso = peso;
    }
    
    public double getAltura(){
        return altura;
    }
    
    public void setAltura(double altura){
        this.altura = altura;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getEspecie(){
        return especie;
    }
    
    public void setEspecie(String especie){
        this.especie = especie;
    }
    
    @Override
    public String toString(){
        return this.nombre + " \n Especie:" + this.especie + " \n Edad:" + this.edad + " \n Peso=" + this.peso + "\n Altura=" + this.altura;
    }
    
}
