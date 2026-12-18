
package mainclass14;
public class Mainclass14 {
    public static void main(String[] args) { 
        Pembayaran tunai = new Tunai();
        Pembayaran ewallet = new E_Walet();
        tunai.bayar(15000);
        ewallet.bayar(20000);
    }
    
}