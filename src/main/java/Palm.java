public class Palm {
    private String namn;
    private double langdIMeter;

    public  Palm(String namn, double langdIMeter){
        this.namn = namn;
        this.langdIMeter = langdIMeter;
    }

    public double literPerDag(){
        return 0.5 * langdIMeter;
    }
}
