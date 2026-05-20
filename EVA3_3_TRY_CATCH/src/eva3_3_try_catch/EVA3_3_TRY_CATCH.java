/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_3_try_catch;

/**
 *
 * @author aldop
 */
public class EVA3_3_TRY_CATCH {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int x=10,y=0,resu=0;
        try{
        resu=x/y;
            System.out.println("NUNCA SE IMPRIME ESTO");
        }catch(ArithmeticException m){
        m.printStackTrace();//Imprime el error generado
        }
        System.out.println("RESU:" + resu);
    }
    
    }
