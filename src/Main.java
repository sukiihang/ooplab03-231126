void space(){
    IO.println();
}
void main(){
    Character A = new Character("A",5);
    Sword S = new Sword(5);
    Shield Sh = new Shield(5);

    A.status();
    space();
    IO.println("level up");
    A.levelUp();
    space();
    A.status();
    space();
    IO.println("Equip sword");
    A.equipSword(S);
    space();
    A.status();
    space();
    IO.println("Sword level up");
    S.levelUp();
    space();
    A.status();
    space();
    IO.println("Unequip sword");
    A.unequipSword();
    space();
    A.status();
    space();
    IO.println("Equip shield");
    A.equipShield(Sh);
    space();
    A.status();

}