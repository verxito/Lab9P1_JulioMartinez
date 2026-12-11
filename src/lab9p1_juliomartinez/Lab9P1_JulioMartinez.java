package lab9p1_juliomartinez;
import java.util.Scanner;
import java.util.ArrayList;
import javax.swing.JOptionPane;
public class Lab9P1_JulioMartinez {
    static Scanner leer = new Scanner(System.in);
    static ArrayList<Mascota> mascotas = new ArrayList<Mascota>();
    static ArrayList<Cita> citas = new ArrayList<Cita>();
    public static void main(String[] args) {
        int op = menu();
        while(op != 6){
            switch (op){
                case 1:{
                    Crear_Mascotas();
                    break;
                }
                
                case 2:{
                    Modificar_Mascota();
                    break;
                }
                
                case 3:{
                    Listar_Mascotas();
                    break;
                }
                
                case 4:{
                    Eliminar_Mascota();
                    break;
                }
                
                case 5:{
                    Administrar_Citas();
                    break;
                }
                
                default:{
                    System.out.println("Ese numero no esta");
                    break;
                }
            }
            op = menu();
        }
        
    }
    
    public static int menu(){
        String Str;
        Str = JOptionPane.showInputDialog(null,
            "MENU\n"
            + "1. Crear Mascota\n"
            + "2. Modificar Mascota\n"
            + "3. Listar Mascotas\n"
            + "4. Eliminar Mascota\n"
            + "5. Administrar Citas"
            + "6. Salir\n"
        );
        int op = Integer.parseInt(Str); 
        return op;
    }
    
    public static void Crear_Mascotas(){
        System.out.println("Ingrese el nombre de la Mascota:");
        String nombre = leer.nextLine();
        while (!validacionNombre(nombre)){
            System.out.println("Ingrese el nombre de la Mascota:");
            nombre = leer.nextLine();
        }
        System.out.println("Ingrese la especie de la mascota:");
        String especie = leer.nextLine();
        while (!validacionNombre(especie)){
            System.out.println("Ingrese la especie de la mascota:");
            especie = leer.nextLine();
        }
        System.out.println("Ingrese la edad de la mascota:");
        int edad = leer.nextInt();
        while (edad < 1){
            System.out.println("Ingrese la edad de la mascota:");
            edad = leer.nextInt();
        }
        System.out.println("Ingrese el peso de la mascota:");
        double peso = leer.nextDouble();
        while (peso < 1){
            System.out.println("Ingrese el peso de la mascota:");
            peso = leer.nextDouble();
        }
        System.out.println("Ingrese la altura de la mascota:");
        double altura = leer.nextDouble();
        while (altura < 1){
            System.out.println("Ingrese la altura de la mascota:");
            altura = leer.nextDouble();
        }
        Mascota temp = new Mascota(edad, peso, altura, nombre, especie);
        mascotas.add(temp);
    }
    
    public static boolean validacionNombre(String nombre){
        boolean sigo = true;
        for (int i = 0; i < nombre.length() ; i++){
            char letra = nombre.charAt(i);
            if ((letra < 65 || letra > 90) && (letra < 97 || letra > 122) && letra != 32){
                sigo = false;
                break;
            }
        }
        for (int j = 0; j < mascotas.size() ; j++){
            if (mascotas.get(j).getNombre().equalsIgnoreCase(nombre)){
                sigo = false;
                break;
            }
        }
        return sigo;
    }
    
    public static void Modificar_Mascota(){
        if (mascotas.isEmpty()){
            System.out.println("No hay mascotas");
        }
        else{
            Listar_Mascotas();
            int Mas_Modi = Masmodi_Menu();
            int modi = modiMenu();
            while (modi != 6){
                switch (modi){
                    case 1:{
                        System.out.println("Ingrese el nuevo nombre de la Mascota:");
                        String nombre = leer.nextLine();
                        while (!validacionNombre(nombre)){
                            System.out.println("Ingrese el nuevo nombre de la Mascota:");
                            nombre = leer.nextLine();
                        }
                        mascotas.get(Mas_Modi).setNombre(nombre);
                        break;
                    }
                
                    case 2:{
                        System.out.println("Ingrese la nueva especie de la mascota:");
                        String especie = leer.nextLine();
                        while (!validacionNombre(especie)){
                            System.out.println("Ingrese la nueva especie de la mascota:");
                            especie = leer.nextLine();
                        }
                        mascotas.get(Mas_Modi).setEspecie(especie);
                        break;
                    }
                
                    case 3:{
                        System.out.println("Ingrese la nueva edad de la mascota:");
                        int edad = leer.nextInt();
                        while (edad < 1){
                            System.out.println("Ingrese la nueva edad de la mascota:");
                            edad = leer.nextInt();
                        }
                        mascotas.get(Mas_Modi).setEdad(edad);
                        break;
                    }
                
                    case 4:{
                        System.out.println("Ingrese el nuevo peso de la mascota:");
                        double peso = leer.nextDouble();
                        while (peso < 1){
                            System.out.println("Ingrese el nuevo peso de la mascota:");
                            peso = leer.nextDouble();
                        }
                        mascotas.get(Mas_Modi).setPeso(peso);
                        break;
                    }
                
                    case 5:{
                        System.out.println("Ingrese la altura de la mascota:");
                        double altura = leer.nextDouble();
                        while (altura < 1){
                            System.out.println("Ingrese la altura de la mascota:");
                            altura = leer.nextDouble();
                        }
                        mascotas.get(Mas_Modi).setAltura(altura);
                        break;
                    }
                    
                    default:{
                        System.out.println("Ese numero no esta");
                    }
                }
                System.out.println("---Lista modificada---");
                Listar_Mascotas();
                modi = modiMenu();
            }
        }
    }
    
    public static int modiMenu(){
        System.out.println("---MODIFICAR---");
        System.out.println("1. Nombre");
        System.out.println("2. Especie");
        System.out.println("3. Edad");
        System.out.println("4. Peso");
        System.out.println("5. Altura");
        System.out.println("6. Salir");
        System.out.print("Ingrese el numero de lo que desea modificar: ");
        int modi = leer.nextInt();
        return modi;
    }
    
    public static int MasModi_Menu(){
        System.out.print("Ingrese el numero de la mascota que quiere modificar: ");
        int mascota = leer.nextInt();
        while (mascota < 0 || mascota >= mascotas.size()){
            System.out.print("Ingrese el numero de la mascota que quiere modificar: ");
            mascota = leer.nextInt();
        }
        return mascota;
    }
    
    public static void Listar_Mascotas(){
        for (int i = 0; i < mascotas.size(); i++){
            System.out.print(i + ".-" + mascotas.toString());
        }
        System.out.println();
    }
    
    public static void Eliminar_Mascota(){
        if (mascotas.isEmpty()){
            System.out.println("No hay mascotas");
        }
        else{
            Listar_Mascotas();
            int num = MasModi_Menu();
        }
    }
}
