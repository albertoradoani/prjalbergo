public class CameraAlbergo {
    private int numCamera;
    private double costoSingola;
    private double costoDoppia;
    private double costoTripla;
    public CameraAlbergo(int nC,double ccS,double ccD,double ccT){
        numCamera = nC;
        costoSingola = ccS;
        costoDoppia = ccD;
        costoTripla = ccT;
    }

    public int getNcamera(){
    return numCamera;
    }
    public double getSingola(){
    return costoSingola;
    }
    public double getDoppia(){
    return costoDoppia;
    }
    public double getTripla(){
    return costoTripla;
    }
    public double calcCosto(int nG,String tC) {
        int giorni = nG;
        String tipoCamera = tC;
        double totale = 0;

        if (giorni >= 10) {
            if (tipoCamera == "S") {
                totale = getSingola() - getSingola() * (10/100);

            }

            if (tipoCamera == "D") {
                totale = getDoppia() - getDoppia() * (10/100);

            }
            if (tipoCamera == "T") {
                totale = getTripla() - getTripla() * (10/100);

            }
        }
        else{
            if (tipoCamera == "S") {
                totale = getSingola() + getSingola() * (4/100);

            }

            if (tipoCamera == "D") {
                totale = getDoppia() + getDoppia() * (4/100);

            }
            if (tipoCamera == "T") {
                totale = getTripla() + getTripla() * (4/100);

            }

        }
        totale = totale*giorni;
        return totale;
    }
    public String display(){
        String txt = "Numero Camera: "+ numCamera;
        return txt;
    }
}
