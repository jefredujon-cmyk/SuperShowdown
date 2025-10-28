package com.pluralsight;

public class ShowdownApp {

    public static void main(String[] args) {

        //create 2 super people
        SuperPerson JD = new SuperPerson("JD", 100);
        SuperPerson Walter = new SuperPerson("Walter", 85);

        //print out the status of each SuperPerson
        System.out.println(JD.getStatus());
        System.out.println(Walter.getStatus());

        //deal some damage
        JD.takeDamage(15);
        Walter.takeDamage(5);

        //print out the status of each SuperPerson
        System.out.println(JD.getStatus());
        System.out.println(Walter.getStatus());

        if (JD.isAlive()) {
            System.out.println("JD Lives!");
        } else {
            System.out.println("JD is in A box");
        }

        if (Walter.isAlive()) {
            System.out.println("Walter Lives!");
        } else {
            System.out.println("Walter is in a box");
        }

        //make these SuperPeople fight each other
        JD.fight(Walter);
        Walter.fight(JD);

        //create a SuperHero form our class SuperHero that extends SuperPerson
        SuperHero myHero = new SuperHero("JD", 100, 25);


        myHero.fight(Walter);


        System.out.println("JD is an instance of: " + JD.getClass());


        System.out.println("JD is an instance of: " + myHero.getClass());

        //test the fighting stuff
        SuperHero hero1 = new SuperHero("JD", 100, 15);
        SuperHero hero2 = new SuperHero("Walter" +
                "", 115, 25);

        //print some stats
        System.out.println("Before fighting " + hero1.getName() + " has " + hero1.getHealth() + " health");
        System.out.println("Before fighting " + hero2.getName() + " has " + hero2.getHealth() + " health");

        hero1.fight(hero2);
        hero2.fight(hero1);

        //print some stats
        System.out.println("After fighting " + hero1.getName() + " has " + hero1.getHealth() + " health");
        System.out.println("After fighting " + hero2.getName() + " has " + hero2.getHealth() + " health");

    }
}

