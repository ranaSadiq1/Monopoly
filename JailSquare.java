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
public class JailSquare extends Square{
    
    public JailSquare(int position) {
        super(position, "JAIL");
    }

    @Override
    public void action(Player player, Game game) {
        System.out.println(player.getName()+ " is visiting jail");
    }
    
}
