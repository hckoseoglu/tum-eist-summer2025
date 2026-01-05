package org.gobblemaps.server;

//----------------------------------------------------------------
// Do not modify existing code! Only add new one!
//----------------------------------------------------------------
public class Utils {

    //See Hint 2 in Task 2 of the description.
    public static class DummyRequest {
        public int[] source;
        public int[] destination;
        public String date;

        public DummyRequest(int[] source, int[] destination, String date) {
            this.source = source;
            this.destination = destination;
            this.date = date;
        }
    }

    public static class DummyResponse {}
}
