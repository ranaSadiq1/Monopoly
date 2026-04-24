/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package monopolyproj;

import java.util.*;
import java.util.ArrayList;

/**
 *
 * @author Toshiba
 */
public class ChanceDeck {
    private ArrayList<ChanceCard> cards;
    private Random rand=new Random();
    
    public ChanceDeck(){
        cards=new ArrayList<>();
        
        cards.add(new ChanceCard("You found 200SAR on the streets!", +200));
        cards.add(new ChanceCard("Pay school fees 100SAR", -100));
        cards.add(new ChanceCard("Hospital bill 150SAR", -150));
        cards.add(new ChanceCard("Bonus from work! +300SAR", +300));
        
        
    }
    public ChanceCard drawCard(){
        return cards.get(rand.nextInt(cards.size()));
    }
}
