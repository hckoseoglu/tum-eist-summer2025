package de.tum.in.ase.eist.restaurant;

public class SaladBar extends Dishes {

    private final static String name = "SaladBar";

    public void makeSalad() {
        System.out.println("Your Salad has been made!");
    }

    public void serveSalad() {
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
