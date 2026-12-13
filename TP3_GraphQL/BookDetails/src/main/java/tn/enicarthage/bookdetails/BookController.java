package tn.enicarthage.bookdetails;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class BookController {

    // ---------- Query ----------

    @QueryMapping
    public Book bookById(@Argument String id) {
        return Book.getById(id);
    }

    @QueryMapping
    public List<Book> books() {
        return Book.getAll();
    }

    @QueryMapping
    public List<Book> booksByCategory(@Argument String categoryId) {
        return Book.getByCategory(categoryId);
    }

    @QueryMapping
    public Author authorById(@Argument String id) {
        return Author.getById(id);
    }

    @QueryMapping
    public List<Author> authors() {
        return Author.getAll();
    }

    @QueryMapping
    public List<Category> categories() {
        return Category.getAll();
    }

    // ---------- relations ----------

    @SchemaMapping
    public Author author(Book book) {
        return Author.getById(book.authorId());
    }

    @SchemaMapping
    public Category category(Book book) {
        return Category.getById(book.categoryId());
    }

    @SchemaMapping(typeName = "Author", field = "books")
    public List<Book> books(Author author) {
        return Book.getByAuthor(author.id());
    }

    // ---------- Mutation ----------

    @MutationMapping
    public Book addBook(@Argument BookInput input) {
        if (Author.getById(input.authorId()) == null) {
            throw new IllegalArgumentException("Auteur inexistant : " + input.authorId());
        }
        if (Category.getById(input.categoryId()) == null) {
            throw new IllegalArgumentException("Categorie inexistante : " + input.categoryId());
        }
        return Book.add(input.name(), input.pageCount(), input.authorId(), input.categoryId());
    }

    @MutationMapping
    public boolean deleteBook(@Argument String id) {
        return Book.delete(id);
    }
}
