package eva3_1o_archivos_objetos;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class EVA3_1O_ARCHIVOS_OBJETOS {

    public static void main(String[] args) throws FileNotFoundException, ClassNotFoundException {

        persona p = new persona("aldo", "p", 24);
        String ruta = "C:\\Users\\aldop\\OneDrive\\Escritorio\\prueba.txt";

        try {
            escribirObj(ruta, p);
            leerobj(ruta);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void escribirObj(String ruta, persona objeto) throws IOException {
        System.out.println();
        File source = new File(ruta);
        FileOutputStream fos = new FileOutputStream(source);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(objeto);
        oos.close();
        fos.close();
   }
    public static void leerobj(String ruta) throws FileNotFoundException, IOException, ClassNotFoundException{
         File source = new File(ruta);
    FileInputStream fis=new FileInputStream(source);
    ObjectInputStream ois=new ObjectInputStream(fis); 
    persona obj=(persona)ois.readObject();
    ois.close();
    } 
}
class persona implements Serializable {

    private String nombre;
    private String apellidos;
    private int edad;

    public persona(String nombre, String apellidos, int edad) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
}