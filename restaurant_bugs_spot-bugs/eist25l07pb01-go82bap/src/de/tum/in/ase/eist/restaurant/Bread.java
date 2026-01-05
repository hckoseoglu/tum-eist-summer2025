package de.tum.in.ase.eist.restaurant;

public class Bread extends Dishes {

    private final static String name = "Bread";

    public void makeBread() {
        System.out.println("Your Bread has been made!");
    }

    public void serveBread() {
        if(Table.getCurrentTableRepresentation().equals(Table.getCleanTableRepresentation())) {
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
