public class Palm extends Vaxt {
    private static final double LITER_PER_METER_OCH_DAG = 0.5;



    public  Palm(String namn, double langdIMeter){
        super(namn, langdIMeter);
    }
    @Override
    public double literPerDag(){
        return LITER_PER_METER_OCH_DAG * getLangdIMeter();
    }
}
