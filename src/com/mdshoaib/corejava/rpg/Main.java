package com.mdshoaib.corejava.rpg;

public class Main {
    public static void main(String[] args) {
        Hero[] party = new Hero[3];
        party[0] = new Archer("Captain",10);
        party[1] = new Mage("James",10,50);
        party[2] = new Warrior("Farid",10);
        for (int round= 1; round <= 3;round++){// Total 3 rounds
            System.out.println("-----Round "+round+" -----");
            for(Hero h : party){
                h.attack();
                h.takeDamage(2);// tell every hero to attack
            }
            System.out.println();// just print a blank line for readability.
        }
    }
    }
