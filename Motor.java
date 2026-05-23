/*
Nama    : Ahmad Zaky, NIM  : 2501082008
Desk    : 
 */
package praktikum21052026;

/**
 *
 * @author Jaki
 */
public class Motor extends Kendaraan {
    double biaya = 250000;

    public Motor(String noPolisi) {
        super(noPolisi);
    }

    public double getBiaya() {
        return biaya;
    }

    public void setBiaya(double biaya) {
        this.biaya = biaya;
    }
    
   public void tampilMotor(){
        tampilData();
        System.out.println("Biaya Rental Motor : " + biaya);
    }

    @Override
   public  void biayaRental() {
    }
}
