public abstract class Cricket implements ICricket {
    protected String batsmanName;
    protected String stadiumName;
    protected int runsScored;

    public Cricket(String batsmanName, String stadiumName, int runsScored){
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.runsScored = runsScored;
    }


    public String getBatsman(){
        return batsmanName;
    }
    public String getStadium(){
        return stadiumName;
    }
    public int getRunsScored(){
        return runsScored;
    }
}
