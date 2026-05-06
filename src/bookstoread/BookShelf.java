package bookstoread;

import org.junit.jupiter.api.BeforeEach;

import java.util.*;

public class BookShelf {
    private BookShelf shelf;

    @BeforeEach
    void init() throws Exception {
        shelf = new BookShelf();
    }
    private final List<String> books = new ArrayList<>();

    public List<String> books() {
        return Collections.unmodifiableList(books);
    }

    public void add(String...bookToAdd) {
        books.addAll(Arrays.asList(bookToAdd));
    }

    public List<String> arrange() {
        books.sort(Comparator.naturalOrder());
        return books;
    }

}
