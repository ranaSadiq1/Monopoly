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
public class GoSquare extends Square{

    public GoSquare(int position) {
        super(position, "GO");
    }

    @Override
    public void action(Player player, Game game) {
        System.out.println(player.getName()+"passed GO + $200");
        player.setCashBalance(player.getCashBalance()+200);
    }
    
}
