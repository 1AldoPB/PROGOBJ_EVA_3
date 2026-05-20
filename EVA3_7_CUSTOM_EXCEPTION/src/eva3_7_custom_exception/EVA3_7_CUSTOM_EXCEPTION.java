/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_7_custom_exception;

/**
 *
 * @author aldop
 */
public class EVA3_7_CUSTOM_EXCEPTION {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
           //  throw new Miexcepcion("EXCEPCION PERSONALIZADA");
        throw new MiexcepcionChecked("EXCEPCION PERSONALIZADA");
        
        } catch (MiexcepcionChecked ex) {
        }

        
    }
    
}
class Miexcepcion extends RuntimeException{
public Miexcepcion(String message){
super(message);
}
}
class MiexcepcionChecked extends Exception{
public MiexcepcionChecked(String message){
    

}

}
