/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_5_trows;

/**
 *
 * @author aldop
 */
public class EVA3_5_TROWS {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try {
            // TODO code application logic here
            System.out.println("LA DIVISION ES " + division(10,0) );
        } catch (Exception ex) {
            System.getLogger(EVA3_5_TROWS.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
    }
    public static int division(int x,int y) throws Exception{
        int resu=0;
        if(y==0)
            throw new Exception("EL VALOR DE LA DIVISION ES CERO");
        resu=x/y;
        return resu;
    
    
    }
}
