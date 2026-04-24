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
public class ChanceCard {
    private String description;
    private int moneyEffect;
    
    public ChanceCard(String description, int moneyEffect){
        this.description=description;
        this.moneyEffect=moneyEffect;
    }

    public String getDescription() {
        return description;
    }
    public void applyEffect(Player p){
        p.setCashBalance(p.getCashBalance()+moneyEffect);
    }
}
