package de.tum.in.ase.eist;
import java.util.List;

public class LinearSearch implements SearchStrategy {

    @Override
    public int performSearch(List<Chapter> chapters, String searched) {
        return linearSearch(chapters, searched);
    }

    private int linearSearch(List<Chapter> chapters, String searched) {
        for (Chapter chapter : chapters) {
            if (searched.equals(chapter.getName())) {
                return chapter.getPageNumber();
            }
        }
        return -1;
    }
}