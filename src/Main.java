//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Garage g1 = new Garage();

        try{
            g1.aggungiVeicolo(new auto("GL023","BMW",-45,true));
            g1.aggungiVeicolo(new moto("GL023","BMW",539923,230));

            System.out.println(g1.StampaPrezzi());

        }catch(IllegalArgumentException e){
            System.err.println(e.getMessage());
        }catch(Exception e){
            System.err.println(e.getMessage());
        }



        }
    }