package de.tum.in.ase.eist.restaurant;

public class Curry extends Dishes {

    private final static String name = "Curry";

    public void makeCurry() {
        System.out.println("Your Curry has been made!");
    }

    public void serveCurry() {
        if(Table.getCurrentTableRepresentation() .equals(Table.getCleanTableRepresentation())) {
            Table.cleanTable();
        }
        if(Table.areCandlesLighted() == false) {
            Table.lightCandles();
        }
        if((Table.getWaterLevel() - 0.5) < .0000001 || Table.getWaterLevel() < 0.5) {
            Table.fillWater();
        }
        Table.readDaysMenu();
        Table.askForFurtherRequests();
    }

    public String getName() {
        return name;
    }

}
