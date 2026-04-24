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
public class NothingSquare extends Square{

    public NothingSquare(int position) {
        super(position, "NOTHING");
    }

    @Override
    public void action(Player player, Game game) {
        System.out.println(player.getName()+" landed on empty space");
    }
    
}
