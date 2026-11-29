public class Sword {
    private double baseDamage;
    private int level;

    public Sword(double baseDamage){
        this.baseDamage = baseDamage;
        this.level = 1;
    }

    public void levelUp(){
        if(this.level < 80){
            this.level++;
        }
    }

    public double dmg(){
        return this.baseDamage*(1+0.1*this.level);
    }

    public double decreasesSwordSpd(double baseRunSpeed , int charlevel){
        return baseRunSpeed*(0.1+0.03*charlevel-(0.08-(0.002*this.level)));
    }
}
