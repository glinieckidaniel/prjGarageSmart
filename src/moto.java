public class moto extends Veicolo{

    private int cilindrata;

    public moto(String targa, String marca, double tariffaBase, int cilindrata) {
        super(targa, marca, tariffaBase);
        this.cilindrata = cilindrata;
    }

    @Override
    public double calcolaCostoGiornaliero(){
        double tariffa=0;

        if(cilindrata<=300){
            tariffa=super.getTariffaBase()*0.85;
        }else {
            tariffa=super.getTariffaBase();
        }
        return tariffa;
    }

    @Override
    public String toString() {
        return "\n MOTO : " + super.toString() +
                "cilindrata=" + cilindrata +
                '}';
    }
}
