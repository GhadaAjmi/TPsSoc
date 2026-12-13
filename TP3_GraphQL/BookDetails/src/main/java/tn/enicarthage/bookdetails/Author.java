package tn.enicarthage.bookdetails;

import java.util.Arrays;
import java.util.List;

public record Author(String id, String firstName, String lastName) {

    private static final List<Author> authors = Arrays.asList(
            new Author("author-1", "Albert", "Camus"),
            new Author("author-2", "Tahar", "Ben Jelloun"),
            new Author("author-3", "Martin", "Fowler"),
            new Author("author-4", "Antoine", "de Saint-Exupery")
    );

    public static Author getById(String id) {
        return authors.stream()
                .filter(a -> a.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static List<Author> getAll() {
        return authors;
    }
}
