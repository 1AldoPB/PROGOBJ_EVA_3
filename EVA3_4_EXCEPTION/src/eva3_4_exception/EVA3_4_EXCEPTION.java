/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_4_exception;

/**
 *
 * @author aldop
 */
public class EVA3_4_EXCEPTION {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int x=10,y=0,resu=0;
        String cade=null;
       int[] arreglo = new int[5];
        try {
            resu =x/y;
        } catch (ArithmeticException  e) {
            System.out.println("error");
        }
        catch(NullPointerException e){
            System.out.println("ERROR");
        }
    }
    
}
