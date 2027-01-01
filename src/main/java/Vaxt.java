public abstract class Vaxt {
    private String namn;
    private double langdIMeter;

    protected Vaxt(String namn, double langdIMeter){
        this.namn = namn;
        this.langdIMeter = langdIMeter;
    }

    public String getNamn(){
        return namn;
    }

    public double getLangdIMeter(){
        return langdIMeter;
   }
   public abstract double literPerDag();
}



