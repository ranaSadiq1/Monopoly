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
public class FreeParkingSquare extends Square{

    public FreeParkingSquare(int position) {
        super(position, "FREE PARKING");
    }

    @Override
    public void action(Player player, Game game) {
        System.out.println(player.getName()+" parked in the free parking space");
    }
    
}
