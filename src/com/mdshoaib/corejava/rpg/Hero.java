package com.mdshoaib.corejava.rpg;

public abstract class Hero {
    protected String name;
    protected int health;
    public Hero(String name, int health){
        this.name= name;
        this.health= health;
    }
    public void takeDamage(int Damage){
        this.health = this.health - Damage;
        System.out.println(this.name +" took "+ Damage +" Damage health is now "+ this.health);
    }
    public abstract void attack();
}
