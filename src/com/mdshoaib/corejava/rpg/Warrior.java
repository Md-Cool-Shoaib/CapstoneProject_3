package com.mdshoaib.corejava.rpg;

public class Warrior extends Hero{
    public Warrior(String name, int health){
        super(name,health);
    }
    @Override
    public void attack(){
        System.out.println(name +" swings a massive broadsword!");
    }
}
