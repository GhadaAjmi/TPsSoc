package tn.enicarthage.bookdetails;

import java.util.Arrays;
import java.util.List;

public record Category(String id, String libelle, String description) {

    private static final List<Category> categories = Arrays.asList(
            new Category("cat-1", "Roman", "Romans et litterature francophone"),
            new Category("cat-2", "Informatique", "Genie logiciel et architecture"),
            new Category("cat-3", "Jeunesse", "Contes et livres pour enfants")
    );

    public static Category getById(String id) {
        return categories.stream()
                .filter(c -> c.id().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static List<Category> getAll() {
        return categories;
    }
}
