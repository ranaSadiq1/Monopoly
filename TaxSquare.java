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
public class TaxSquare extends Square{
    private int tax;
    public TaxSquare(int position, int tax) {
        super(position, "TAX");
        this.tax=tax;
    }

    @Override
    public void action(Player player, Game game) {
        System.out.println(player.getName()+" pays tax of $"+ tax);
        player.setCashBalance(player.getCashBalance()-tax);
    }
    
}
