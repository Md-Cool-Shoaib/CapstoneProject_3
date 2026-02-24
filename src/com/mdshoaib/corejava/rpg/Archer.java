package com.mdshoaib.corejava.rpg;

public class Archer extends Hero{
    public Archer(String name, int health){
        super(name, health);
    }
    @Override
    public void attack(){
        System.out.println(name +" fires a piercing arrow!");
    }
}
