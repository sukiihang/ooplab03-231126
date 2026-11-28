public class Character {
    private String name;
    private int level;
    private double hp;
    private double mana;
    private double attack;
    private double defense;
    private double baseSpeed;
    private Sword equippedSword;
    private Shield equippedShield;


    public Character (String name,double baseSpeed){
        this.name = name;
        this.level = 1;
        this.baseSpeed = baseSpeed;
        this.hp = maxHp();
        this.attack = atk();
        this.defense = def();
        this.mana = maxMana();
        this.equippedSword = null;
        this.equippedShield = null;
    }

    public double maxHp(){
        return 100+10*this.level;
    }

    public double maxMana(){
        return 50+2*this.level;
    }

    public double def(){
        return 10+1.2*this.level;
    }

    public double atk(){
        return 15+1.5*this.level;
    }

    public double maxSpd(){
        return this.baseSpeed*(0.1+0.03*this.level);
    }

    public double atkdmg(){
        if(this.equippedSword != null){
            return this.atk()+this.equippedSword.dmg();
        }else {
            return this.atk();
        }
    }

    public double maxDef(){
        if(this.equippedShield != null){
            return this.def()+this.equippedShield.def();
        }else {
            return this.def();
        }
    }

    public void equipSword(Sword sword){
        if(equippedShield == null){
            this.equippedSword = sword;
        }
    }

    public void unequipSword(){
        this.equippedSword = null;
    }

    public void equipShield(Shield shield){
        if(equippedSword == null){
            this.equippedShield = shield;
        }
    }

    public void unequipShield(){
        this.equippedShield = null;
    }

    public void levelUp(){
        this.level++;
        this.hp = maxHp();
        this.mana = maxMana();
        this.defense = def();
    }

    public double runSpeed(){
        if (equippedSword != null) {
            return this.equippedSword.decreasesSwordSpd(this.baseSpeed,this.level);
        } else if (equippedShield != null) {
            return this.equippedShield.decreasesShieldSpd(this.baseSpeed,this.level);
        }else {
            return maxSpd();
        }
    }



    public void receivedmg(double opponentdmg){
        if (this.equippedShield != null){
            this.hp = this.hp - (opponentdmg-(this.defense+this.equippedShield.def()));
        }else {
            this.hp = this.hp - (opponentdmg-this.defense);;
        }
    }

    public void status(){
        IO.println("HP : " + this.hp + "/" + maxHp());
        IO.println("ATK : " + atkdmg());
        IO.println("Mana : " + this.mana + "/" + maxMana());
        IO.println("SPD : " + runSpeed());
        IO.println("DEF : " + maxDef());
        if (equippedSword != null) {
            IO.println("equipment : Sword");
        } else if (equippedShield != null) {
            IO.println("equipment : Shield");
        }else if (equippedSword == null && equippedShield == null){
            IO.println("equipment : Not equipment");
        }
    }
}
