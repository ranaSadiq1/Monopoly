/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package monopolyproj;

/**
 *
 * @author Toshiba
 */
public abstract class Square {
    private int position;
    private String name;
    
    public Square(int position, String name){
        this.position=position;
        this.name=name;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public void setName(String name) {
        this.name = name;
    }

    
    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }
    public abstract void action(Player player, Game game);
    
}
