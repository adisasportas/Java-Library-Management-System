package library.service;

import library.model.Book;
import library.model.Loan;
import library.model.Member;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class LibraryRulesTest {
    private Library library;
    private final BookFactory factory = new BookFactory();
    private Member member;

    @BeforeEach
    void setUp() {
        library = new Library();
        member = new Member("M1", "Dana");
        library.addMember(member);
    }

    @Test
    void referenceBooksCannotBeBorrowed() {
        Book reference = factory.createBook("reference", "R1", "Encyclopedia", "Various", 2000);
        library.addBook(reference);
        assertNull(library.borrowBook(reference, member));
    }

    @Test
    void duplicateBookIdIsRejected() {
        library.addBook(new Book("B1", "A", "X", 2000));
        assertThrows(IllegalArgumentException.class, () -> library.addBook(new Book("B1", "B", "Y", 2001)));
    }

    @Test
    void duplicateMemberIdIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> library.addMember(new Member("M1", "Other")));
    }

    @Test
    void borrowedBookAndBorrowingMemberCannotBeRemoved() {
        Book book = new Book("B1", "A", "X", 2000);
        library.addBook(book);
        Loan loan = library.borrowBook(book, member);

        assertFalse(library.removeBook(book));
        assertFalse(library.removeMember(member));

        library.returnBook(loan);
        assertTrue(library.removeBook(book));
        assertTrue(library.removeMember(member));
    }

    @Test
    void loanIsDueAfterLoanPeriod() {
        Book book = new Book("B1", "A", "X", 2000);
        library.addBook(book);
        Loan loan = library.borrowBook(book, member);
        long days = TimeUnit.MILLISECONDS.toDays(loan.getDueDate().getTime() - loan.getBorrowDate().getTime());
        assertEquals(Library.LOAN_PERIOD_DAYS, days);
    }

    @Test
    void booksViewIsReadOnly() {
        assertThrows(UnsupportedOperationException.class, () -> library.getBooks().add(new Book("B9", "A", "X", 1)));
    }
}
