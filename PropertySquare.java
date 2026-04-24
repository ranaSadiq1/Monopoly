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
public class PropertySquare extends Square{
    private Property property;
    private PropertyManager manager;

    public PropertySquare(int position, Property property, PropertyManager manager) {
        super(position, "");
        this.property=property;
        this.manager=manager;
    }

    
    
    
    @Override
    public void action(Player player, Game game) {
        System.out.println(player.getName()+" landed on "+property.name);
        if(property.owner==null){
            if(player.getCashBalance()>=property.price){
                System.out.println(player.getName()+" bought "+property.name);
                player.setCashBalance(player.getCashBalance()-property.price);
                player.addProperty(property);
                property.setOwner(player);
        }
        else{
            System.out.println(player.getName()+" does not have enough money");
        }
        }
        else if(property.owner!=player){
            int rent=property.calculateRent(manager);
            System.out.println(player.getName()+" pays rent of $"+ rent+" to "+property.owner.getName());
            
            player.setCashBalance(player.getCashBalance()-rent);
            property.owner.setCashBalance(property.owner.getCashBalance()+rent);
        }
        
    }
    
}
