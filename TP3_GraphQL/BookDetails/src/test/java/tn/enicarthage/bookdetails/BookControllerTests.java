package tn.enicarthage.bookdetails;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.GraphQlTest;
import org.springframework.graphql.test.tester.GraphQlTester;

@GraphQlTest(BookController.class)
class BookControllerTests {

    @Autowired
    private GraphQlTester graphQlTester;

    @Test
    void bookByIdRetourneLeLivreEtSonAuteur() {
        GraphQlTester.Response response = graphQlTester.document("""
                        query {
                          bookById(id: "book-1") {
                            name
                            author { lastName }
                          }
                        }
                        """)
                .execute();

        response.path("bookById.name").entity(String.class).isEqualTo("L'Etranger");
        response.path("bookById.author.lastName").entity(String.class).isEqualTo("Camus");
    }
}
