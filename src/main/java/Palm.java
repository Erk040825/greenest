public class Palm {
    private static final double LITER_PER_METER_OCH_DAG = 0.5;
    private String namn;
    private double langdIMeter;

    public  Palm(String namn, double langdIMeter){
        this.namn = namn;
        this.langdIMeter = langdIMeter;
    }

    public double literPerDag(){
        return LITER_PER_METER_OCH_DAG * langdIMeter;
    }
}
