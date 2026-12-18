
package mainclass14;
public class E_Walet implements Pembayaran { 

    @Override
    public void bayar(int jumlah) { 
        System.out.println("Pembayaran e-wallet sebesar Rp" + jumlah + " berhasil."); 
    }
}
