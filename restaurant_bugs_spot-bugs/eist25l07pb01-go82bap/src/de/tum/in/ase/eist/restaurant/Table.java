package de.tum.in.ase.eist.restaurant;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Table {

    private static boolean areCandlesLighted = false;
    private static double waterLevel = 0.4;
    public static final  List<String> daysMenu = List.of("soup", "curry", "samosas");

    private static String currentTableRepresentation =   "|||||||\n" +
                                                        "|  *  |\n" +
                                                        "|'   '|\n" +
                                                        "|    *|\n" +
                                                        "| &   |\n" +
                                                        "|||||||" ;

    private static String cleanTableRepresentation = "|||||||\n" +
                                                    "|     |\n" +
                                                    "|     |\n" +
                                                    "|     |\n" +
                                                    "|     |\n" +
                                                    "|||||||" ;

    private static Map<String, Integer> flowersOnTable = new HashMap<>();

    public static void addFlowers(String flowerType, Integer number) {
        flowersOnTable.put(flowerType, number);
    }

    public static void cleanTable() {
        currentTableRepresentation = cleanTableRepresentation;
    }

    public static void lightCandles() {
        areCandlesLighted = true;
    }

    public static void fillWater() {
        waterLevel = 1.0;
    }

    public static void drinkWater(double drankWater) {
        waterLevel = Math.max(0, waterLevel - drankWater);
    }

    public static String readDaysMenu() {
        return "Today's specials include: Aniruddhs mystery " + daysMenu.get(0) + ", delicious " + daysMenu.get(1) +
                ", and world class " + daysMenu.get(2) + ".";
    }

    @edu.umd.cs.findbugs.annotations.SuppressFBWarnings("DM_DEFAULT_ENCODING")
    public static void singSong() {
        FileReader fileReader = null;
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader("src/de/tum/in/ase/eist/restaurant/Music.txt");
            bufferedReader = new BufferedReader(fileReader);

            String line;
            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (fileReader != null) {
                    fileReader.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    public static String askForFurtherRequests() {
        return "Dear Sir/Madam hope you are enjoying your evening and food. Is there anything else that I can get for you?";
    }

    // Write getters for priavte fields
    public static String getCurrentTableRepresentation() {
        return currentTableRepresentation;
    }

    public static String getCleanTableRepresentation() {
        return cleanTableRepresentation;
    }

    public static Map<String, Integer> getFlowersOnTable() {

        // Return a copy of the map to avoid external modification
        Map<String, Integer> copy = new java.util.HashMap<>(Table.flowersOnTable);
        return copy;

    }

    public static void setCurrentTableRepresentation(String currentTableRepresentation) {
        Table.currentTableRepresentation = currentTableRepresentation;
    }

    public static boolean areCandlesLighted() {
        return areCandlesLighted;
    }

    public static double getWaterLevel() {
        return waterLevel;
    }

    public static void setWaterLevel(double waterLevel) {
        Table.waterLevel = waterLevel;
    }

    public static void setAreCandlesLighted(boolean areCandlesLighted) {
        Table.areCandlesLighted = areCandlesLighted;
    }

}
