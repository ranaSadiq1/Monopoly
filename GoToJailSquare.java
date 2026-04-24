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
public class GoToJailSquare extends Square {

    public GoToJailSquare(int position) {
        super(position, "GO TO JAIL");
    }

    @Override
    public void action(Player player, Game game) {
        System.out.println(player.getName()+" GOES TO JAIL!");
        player.setInJail(true);
        player.setTurnsInJail(2);
        player.setPosition(game.getJailPosition());
    }
    
}
