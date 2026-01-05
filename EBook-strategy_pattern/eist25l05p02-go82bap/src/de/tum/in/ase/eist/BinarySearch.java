package de.tum.in.ase.eist;
import java.util.List;

public class BinarySearch implements SearchStrategy {

    @Override
    public int performSearch(List<Chapter> chapters, String searched) {

        return binarySearch(chapters, searched);
    }

    private int binarySearch(List<Chapter> chapters, String searched) {

        //chapters.sort(Comparator.comparing(Chapter::getName));

        int low = 0;
        int high = chapters.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            Chapter midChapter = chapters.get(mid);

            if (midChapter.getName().equals(searched)) {
                return midChapter.getPageNumber();
            } else if (midChapter.getName().compareTo(searched) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
