package de.tum.in.ase.eist;

import java.util.List;

public class Context {

    private List<Chapter> book;
    private SearchStrategy searchAlgorithm;

    public Context() {
    }

    public Context(List<Chapter> book, SearchStrategy searchAlgorithm) {
        this.searchAlgorithm = searchAlgorithm;
        this.book = book;
    }

    public boolean isChaptersSortedByName() {
      // check if chapters are sorted by name
        for (int i = 0; i < book.size() - 1; i++) {
            if (book.get(i).getName().compareTo(book.get(i + 1).getName()) > 0) {
                return false;
            }
        }
        return true;
    }

    public int search(String chapterName) {
        return searchAlgorithm.performSearch(this.book, chapterName);
    }

    public List<Chapter> getBook() {
        return book;
    }

    public void setBook(List<Chapter> book) {
        this.book = book;
    }

    public SearchStrategy getSearchAlgorithm() {
        return searchAlgorithm;
    }

    public void setSearchAlgorithm(SearchStrategy searchAlgorithm) {
        this.searchAlgorithm = searchAlgorithm;
    }

}
