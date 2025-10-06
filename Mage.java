/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monzalesproblem2;

/**
 *
 * @author User
 */
public abstract class Mage extends Character {
    private int mana;

    public Mage(int mana,String name,int health) {
        this.mana = mana;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    @Override
    public void attack(){
        if(getWeapon() == null) {
            System.out.println("Error: Mage must have a weapon to attack!");
            return;
        }
        if (mana <= 0){
            System.out.println("Error: Mage has no mana left to attack! ");
            return;
            
        }
    } 

    private Object getWeapon() {
    
    
    
   
        
    

   
    

  
       
    
    


