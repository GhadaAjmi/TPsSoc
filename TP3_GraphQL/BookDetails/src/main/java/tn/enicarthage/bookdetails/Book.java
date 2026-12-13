package tn.enicarthage.bookdetails;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public record Book(String id, String name, int pageCount, String authorId, String categoryId) {

    private static final AtomicInteger sequence = new AtomicInteger(5);

    private static final List<Book> books = new ArrayList<>(List.of(
            new Book("book-1", "L'Etranger", 184, "author-1", "cat-1"),
            new Book("book-2", "La Peste", 352, "author-1", "cat-1"),
            new Book("book-3", "La Nuit sacree", 190, "author-2", "cat-1"),
            new Book("book-4", "Refactoring", 448, "author-3", "cat-2"),
            new Book("book-5", "Le Petit Prince", 96, "author-4", "cat-3")
    ));

    public static Book getById(String id) {
        return books.stream()
                .filter(b -> b.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static List<Book> getAll() {
        return books;
    }

    public static List<Book> getByAuthor(String authorId) {
        return books.stream().filter(b -> b.authorId().equals(authorId)).toList();
    }

    public static List<Book> getByCategory(String categoryId) {
        return books.stream().filter(b -> b.categoryId().equals(categoryId)).toList();
    }

    public static Book add(String name, int pageCount, String authorId, String categoryId) {
        Book book = new Book("book-" + sequence.incrementAndGet(), name, pageCount, authorId, categoryId);
        books.add(book);
        return book;
    }

    public static boolean delete(String id) {
        return books.removeIf(b -> b.id().equals(id));
    }
}
