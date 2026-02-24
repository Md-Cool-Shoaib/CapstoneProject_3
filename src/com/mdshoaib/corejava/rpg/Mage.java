package com.mdshoaib.corejava.rpg;

public class Mage extends Hero {
    int mana;
    public Mage(String name, int health,int mana){
        super(name,health);
        this.mana = mana;
    }
    @Override
    public void attack() {
        if (mana >= 20){
            this.mana= this.mana -20;
            System.out.println(name + " casts a blazing fireball! (Mana Left: "+ this.mana +")");
        }else{
            System.out.println(name +" Tries to cast fireball but out of mana!");
        }

    }
}
