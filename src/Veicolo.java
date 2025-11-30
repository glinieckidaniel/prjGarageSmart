public abstract class Veicolo {
    private String targa;
    private String marca;
    private double tariffaBase;


    public Veicolo(String targa, String marca, double tariffaBase) {
        if(tariffaBase<0){
            throw new IllegalArgumentException("la tariffa deve essere maggiore di 0");
        }
        this.targa = targa;
        this.marca = marca;
        this.tariffaBase = tariffaBase;
    }

    public double getTariffaBase() {
        return tariffaBase;
    }

    public abstract double calcolaCostoGiornaliero();

    @Override
    public String toString() {
        return "Veicolo{" +
                "targa='" + targa + '\'' +
                ", marca='" + marca + '\'' +
                ", tariffaBase=" + tariffaBase +
                '}';
    }
}
