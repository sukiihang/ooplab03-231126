public class Shield {
    private double baseDefense;
    private int level;

    public Shield(double baseDefense){
        this.baseDefense = baseDefense;
        this.level = 1;
    }

    public void levelUp(){
        if(this.level < 80){
            this.level++;
        }
    }

    public double def(){
        return this.baseDefense*(1+0.05*level);
    }

    public double decreasesShieldSpd(double baseRunSpeed , int charlevel){
        return baseRunSpeed*(0.1+0.03*charlevel-(0.12-(0.0015*this.level)));
    }
}
