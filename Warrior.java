/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monzalesproblem2;

/**
 *
 * @author User
 */
public class Warrior extends Character {
    private int armor_strength;

    public Warrior(int armor_strength,String name,int level,int health,Weapon weapon) { 
       
        this.armor_strength = armor_strength;
    }

    public int getArmor_strength() {
        return armor_strength;
    }

    public void setArmor_strength(int armor_strength) {
        this.armor_strength = armor_strength;
    }

    @Override
    public void attack() {
        if(getWeapon()== null){
            System.out.println("Error:" + getName() + "must have a weapon to attack!");
        }else{
            System.out.println("Sword" + getName() + "attacks using");
        }
    }

    @Override
    public void defend() {
        System.out.println("shield" + getName() + " defends with armor strength of " + armor_strength + "!");
     
    }

    @Override
    public String toString() {
        return "Warrior{" + "armor_strength=" + armor_strength + '}';
    }

    private Object getWeapon() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private String getName() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
   
    }
}

    


    

 
    
    
    
    
    

