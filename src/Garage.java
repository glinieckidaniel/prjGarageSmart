import java.util.ArrayList;
public class Garage {

    private ArrayList<Veicolo> veicoli;

    public Garage() {
        this.veicoli = new ArrayList<>();
    }

    public void aggungiVeicolo(Veicolo v){
        this.veicoli.add(v);
    }

    public String StampaPrezzi(){
        String t = "";
        for(Veicolo v : this.veicoli){
            t += v.toString() + " - Prezzo: " + v.calcolaCostoGiornaliero() + " euro\n";
        }
        return t;
    }

}
