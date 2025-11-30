public class auto extends Veicolo{

    private boolean haGPS;

    public auto(String targa, String marca, double tariffaBase, boolean haGPS) {
        super(targa, marca, tariffaBase);
        this.haGPS = haGPS;
    }

    @Override
    public double calcolaCostoGiornaliero(){
        double costG = 0;
        if(haGPS==true) {
            costG = super.getTariffaBase() + 10;
        }else{
            costG = super.getTariffaBase();
        }
        return costG;
    }

    @Override
    public String toString() {
        return "\n AUTO : " + super.toString() +
                "haGPS=" + haGPS +
                '}';
    }
}
