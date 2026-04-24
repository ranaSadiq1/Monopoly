/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package monopolyproj;

import java.util.*;

class Property {
    String name;//name of property
    String colorGroup; //colour group property is in
    int price;//price of property
    int baseRent;//amount player pays when lands on this property
    Player owner; //player who owns the land, set to null at first
    boolean isTrainStation; //true if indeed trainstation, cz its got special rent calculation

    public Property(String name, String colorGroup, int price, int baseRent, boolean isTrainStation) {
        this.name = name;
        this.colorGroup = colorGroup;
        this.price = price;
        this.baseRent = baseRent;
        this.owner = null;
        this.isTrainStation = isTrainStation;
    }

    public int getBaseRent() {
        return baseRent;
    }

    public void setBaseRent(int baseRent) {
        this.baseRent = baseRent;
    }
    
        
  
    public void setOwner(Player playerName) {
        this.owner = playerName;
    }

    public int calculateRent(PropertyManager manager) {
        if (owner == null) {
            return 0;
        }//if no body has owned the property beforehand, its free

        int finalRent = baseRent;
        //check if owner owns all trainstations/all property in colorgroup
        if (isTrainStation) {
           
            List<Property> trains = manager.getTrainStations();
            boolean ownsAllTrains = true;
            for (Property t : trains) {
                if (!owner.equals(t.owner)) {
                    ownsAllTrains = false;
                    break;
                }
            }
            if (ownsAllTrains) finalRent *= 2;
            //if property is train station, check if the same owner owns all the train station, if yes double the rent
        } else {
            
            List<Property> group = manager.getByColorGroup(colorGroup);
            boolean ownsFullSet = true;
            for (Property p : group) {
                if (!owner.equals(p.owner)) {
                    ownsFullSet = false;
                    break;
                }
            }
            if (ownsFullSet) finalRent *= 2;
        }//if not all property is trains stations, does the owner own all the properties in the colorgroup? if yes, double rent

        return finalRent;
    }
}

class PropertyManager {
    List<Property> allProperties = new ArrayList<>();

    public void addProperty(Property p) {
        allProperties.add(p);
    }

    public List<Property> getByColorGroup(String group) {//group is the name of the color group
        List<Property> result = new ArrayList<>();
        for (Property p : allProperties) {
            if (!p.isTrainStation && p.colorGroup.equals(group)) {
                result.add(p);
            }
        }
        return result;
    }

    public List<Property> getTrainStations() {//unlike the previous method, no arguments accepted here cz train stations dont belong in group
        List<Property> trains = new ArrayList<>();
        for (Property p : allProperties) {
            if (p.isTrainStation) {
                trains.add(p);
            }
        }
        return trains;
    }
}
