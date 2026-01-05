package de.tum.in.ase.eist.restaurant;

public class IceCreamStand extends Dishes {

    private final static String name = "IceCreamStand";

    public void makeIceCream() {
        System.out.println("Your Ice Cream has been made!");
    }

    public void serveIceCream() {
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
