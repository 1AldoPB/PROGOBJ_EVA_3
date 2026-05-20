/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_9_escritura;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.imageio.stream.FileImageOutputStream;

/**
 *
 * @author aldop
 */
public class EVA3_9_ESCRITURA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String ruta = "C:\\Users\\aldop\\OneDrive\\Escritorio\\prueba.txt";
        try {
            writeUsingFiles(ruta, "SOY BATMAN!!!!!!");
        } catch (IOException ex) {
            System.getLogger(EVA3_9_ESCRITURA.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public static void writeUsingFiles(String ruta,String texto) throws IOException{
    System.out.println("ESCRITURA DE ARCHIVOS USANDO FILES");
    Path path = Paths.get(ruta+ "Archivo.files");
    Files.write(path, texto.getBytes());
    File source = new File(ruta);
        FileOutputStream fos=new FileOutputStream(source);
    OutputStreamWriter osw=new OutputStreamWriter(fos);
    BufferedWriter br=new BufferedWriter(osw);
    
    
    }
public static void WriteUsingFileWrite(String ruta,String texto) throws IOException{
    System.out.println("LECTURA USANDO FILE WRITER");
    File source=new File(ruta + "archivoFileWriter.txt");
    FileWriter filewriter=new FileWriter(source);
    filewriter.write(texto);
    filewriter.close();
            }
}