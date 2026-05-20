package eva3_8_lectura;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class EVA3_8_LECTURA {

    public static void main(String[] args) {
        String ruta = "C:\\Users\\aldop\\OneDrive\\Escritorio\\prueba.txt";
        try {
            readUsingFiles(ruta);
            readUsingScanner(ruta);
            readUsingBufferedReader(ruta);
        } catch (IOException ex) {
            System.getLogger(EVA3_8_LECTURA.class.getName())
                    .log(System.Logger.Level.ERROR, (String) null, ex);
            ex.printStackTrace();
        }
    }

    public static void readUsingFiles(String ruta)
            throws FileNotFoundException, IOException {
        System.out.println("LECTURA DE ARCHIVOS USANDO FILES");
        Path path = Paths.get(ruta);
        String cade = Files.readString(path);
        System.out.println(cade);
    }
    public static void readUsingScanner(String ruta)
            throws FileNotFoundException {
        System.out.println("LECTURA DE ARCHIVOS USANDO SCANNER");
        File source = new File(ruta);
        Scanner scanner = new Scanner(source);
        String cade = "";
        int cont = 1;
        while (scanner.hasNextLine()) {
            cade = scanner.nextLine();
            System.out.println(cont + "- " + cade);

            cont++;
        }

        scanner.close();
    }
public static void readUsingBufferedReader(String ruta) throws FileNotFoundException, IOException{
    System.out.println("LECTURA USANDO BUFFER READER");
    File source = new File(ruta);
    FileInputStream fis= new FileInputStream(source);
    InputStreamReader isr=new InputStreamReader(fis);
    BufferedReader br= new BufferedReader(isr);
    String cade;
    while((cade=br.readLine())!=null){
        System.out.println(cade);

    }
br.close();
}
}