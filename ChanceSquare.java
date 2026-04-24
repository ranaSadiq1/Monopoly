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
public class ChanceSquare extends Square {
    private ChanceDeck deck;
    
    public ChanceSquare(int position, ChanceDeck deck) {
        super(position, "CHANCE");
        this.deck=deck;
    }

    @Override
    public void action(Player player, Game game) {
        ChanceCard card=deck.drawCard();
        System.out.println(player.getName()+" picked a CHANCE card: "+card.getDescription());
        card.applyEffect(player);
    
}
}
