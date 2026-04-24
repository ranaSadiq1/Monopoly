/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package monopolyproj;


import java.util.ArrayList;
import java.util.List;


public class Player implements Comparable<Player> {
    private String name;
    private int playerId;
    private String token;
    private int position;
    private int cashBalance;
    private boolean inJail;
    private int turnsInJail;
    private List<Property> ownedProperties;
    private static final int SALARY = 200;
    private static final int Intinail_Cash = 1500 ; 
    
    
    public Player(int playerId, String name, String token, int initialCash ) {
        this.name = name;
        this.token = token;
        this.playerId = playerId;
        this.position = 0;
        this.cashBalance = Intinail_Cash;
        this.inJail = false;
        this.turnsInJail = 0;
       this.ownedProperties = new ArrayList<>();
      
       
    }
    
    //class move
    public void move(int steps, int boardSize) {
        if (inJail){
            System.out.println(name + "is in Jail and cannot move!");
            return;
        }
        position = ( position + steps )%40;
        if ( position < steps ){
            cashBalance += 40;
            System.out.println( name +"passed GO and received 200$");
        }
        System.out.println( name +"moved to position "+ position);
    }
   
    
    //Add Property
    public void addProperty(Property property) {
        if(property!=null)
        ownedProperties.add(property);
    }
    
    
    //Clas NetWorth
    public int NetWorth() {
        int netWorth = cashBalance;
        for (Property p : ownedProperties) {
            netWorth += p.getBaseRent();
        }
        return netWorth;
    }
    
    
    //class enterJila
    public void enterJail() {
        inJail = true;
        turnsInJail = 2;
        position = 9; // Jail position
        System.out.println(name + " was sent to jail!");
    }
    
    
    //class releaseFromJail
    public void in_out_Jail() {
        if (inJail == true) {
            turnsInJail++;
            if (turnsInJail >= 1) { // Max 1 turn in jail
                inJail = false;
                System.out.println("  (" + token + ") " + name + " is in jail. It is time to get out.");
            } else {
                System.out.println("  (" + token + ") " + name + " is in jail. You are passing this turn.");
            }
        }
    }

       //Class add
    public void addCash(double amount) {
    cashBalance += amount;
        }

       // Class ded
    public void deductCash(double amount) {
    cashBalance -= amount;
       }


    // Getters and Setters
    public String getName() {
        return name; 
    }
    public String getToken() {
        return token;
    }
    public int getPlayerId() {
        return playerId;
    }
    public int getPosition() { 
        return position; 
    }
    public void setPosition(int position) {
        this.position = position; 
    }
    public int getCashBalance() { 
        return cashBalance; 
    }
    public boolean getInJail() {
        return inJail; 
    }
    public List<Property> getOwnedProperties() { 
        return ownedProperties; 
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setCashBalance(int cashBalance) {
        this.cashBalance = cashBalance;
    }

    public void setInJail(boolean inJail) {
        this.inJail = inJail;
    }

    public void setTurnsInJail(int turnsInJail) {
        this.turnsInJail = turnsInJail;
    }

    public void setOwnedProperties(List<Property> ownedProperties) {
        this.ownedProperties = ownedProperties;
    }

    public int getTurnsInJail() {
        return turnsInJail;
    }

    public boolean isInJail() {
        return inJail;
    }
    
  
    
    //class compare
    @Override
    public int compareTo(Player other) {
        return other.NetWorth() -  this.NetWorth() ;
    }
    
    
    //String
    @Override
    public String toString() {
        return token + " " + name;
    }
}
