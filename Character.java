/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monzalesproblem2;

/**
 *
 * @author User
 */
public abstract class Character {
    private String name;
    private int level;
    private  int health;
    private Weapon weapon;

    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }


    @Override
    public String toString() {
        return "Character{" + "name=" + name + ", level=" + level + ", health=" + health + ", weapon=" + weapon + '}';
    }
    
    //Abstract Method
    public abstract void attack();
    public abstract void defend();
}
