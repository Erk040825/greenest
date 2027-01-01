public class Kaktus extends Vaxt {
    private static final double LITER_PER_DAG = 0.02;

    public Kaktus(String namn, double langdIMeter){
        super(namn, langdIMeter);
    }

    @Override
    public double literPerDag(){
        return LITER_PER_DAG;
    }
}
