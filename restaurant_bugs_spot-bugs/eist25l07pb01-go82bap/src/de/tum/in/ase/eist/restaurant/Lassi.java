package de.tum.in.ase.eist.restaurant;

public class Lassi extends Dishes {

    private final static String name = "Lassi";

    public void makeLassi() {
        System.out.println("Your Lassi (Indian Drink) has been made!");
    }

    public void serveLassi() {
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
