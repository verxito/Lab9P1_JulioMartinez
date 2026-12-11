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
        while(op != 2){
            switch (op){
                case 1:{
                    Ejercicio1();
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
            "---MENU---\n"
            + "1. \n"
            + "2. \n"
            + "3. \n"
            + "4. Salir\n"
        );
        int op = Integer.parseInt(Str); 
        return op;
    }
    
    public static void Ejercicio1(){
        int op = 0;
        while (op != 4){
            System.out.println("2. ");
            System.out.println("2. ");
            System.out.println("2. ");
            System.out.println("2. ");
        }
    }
    
    
}
